package com.duoc.maquinaria.service;

import com.duoc.maquinaria.dto.MaquinariaRequest;
import com.duoc.maquinaria.dto.MaquinariaResponse;
import com.duoc.maquinaria.exception.ResourceNotFoundException;
import com.duoc.maquinaria.model.Maquinaria;
import com.duoc.maquinaria.model.Usuario;
import com.duoc.maquinaria.repository.MaquinariaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MaquinariaServiceTest {

    @Mock
    private MaquinariaRepository maquinariaRepository;

    @Mock
    private UsuarioService usuarioService;

    @InjectMocks
    private MaquinariaService maquinariaService;

    private Maquinaria maquinaria;
    private Usuario propietario;

    @BeforeEach
    void setUp() {
        propietario = new Usuario();
        propietario.setId(1L);
        propietario.setUsername("owner");
        propietario.setNombre("Propietario Test");

        maquinaria = new Maquinaria();
        maquinaria.setId(1L);
        maquinaria.setNombre("Tractor Test");
        maquinaria.setDescripcion("Tractor de prueba");
        maquinaria.setEstado(Maquinaria.Estado.DISPONIBLE);
        maquinaria.setPropietario(propietario);
        maquinaria.setPrecioDiario(100000.0);
        maquinaria.setCategoria("Tractores");
    }

    @Test
    void testObtenerTodas() {
        List<Maquinaria> maquinarias = Arrays.asList(maquinaria);
        when(maquinariaRepository.findAll()).thenReturn(maquinarias);

        List<MaquinariaResponse> resultado = maquinariaService.obtenerTodas();

        assertEquals(1, resultado.size());
        assertEquals("Tractor Test", resultado.get(0).getNombre());
        verify(maquinariaRepository, times(1)).findAll();
    }

    @Test
    void testObtenerPorId_Existente() {
        when(maquinariaRepository.findById(1L)).thenReturn(Optional.of(maquinaria));

        MaquinariaResponse resultado = maquinariaService.obtenerPorId(1L);

        assertNotNull(resultado);
        assertEquals("Tractor Test", resultado.getNombre());
        assertEquals("DISPONIBLE", resultado.getEstado());
        verify(maquinariaRepository, times(1)).findById(1L);
    }

    @Test
    void testObtenerPorId_NoExistente() {
        when(maquinariaRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            maquinariaService.obtenerPorId(999L);
        });
        verify(maquinariaRepository, times(1)).findById(999L);
    }

    @Test
    void testObtenerDisponibles() {
        List<Maquinaria> disponibles = Arrays.asList(maquinaria);
        when(maquinariaRepository.findByEstado(Maquinaria.Estado.DISPONIBLE)).thenReturn(disponibles);

        List<MaquinariaResponse> resultado = maquinariaService.obtenerDisponibles();

        assertEquals(1, resultado.size());
        assertEquals("DISPONIBLE", resultado.get(0).getEstado());
        verify(maquinariaRepository, times(1)).findByEstado(Maquinaria.Estado.DISPONIBLE);
    }

    @Test
    void testCrear_Exitoso() {
        MaquinariaRequest request = new MaquinariaRequest();
        request.setNombre("Nueva Maquinaria");
        request.setDescripcion("Descripción");
        request.setEstado("DISPONIBLE");
        request.setPropietarioId(1L);
        request.setPrecioDiario(150000.0);
        request.setCategoria("Cosechadoras");

        when(usuarioService.obtenerPorId(1L)).thenReturn(propietario);
        when(maquinariaRepository.save(any(Maquinaria.class))).thenReturn(maquinaria);

        MaquinariaResponse resultado = maquinariaService.crear(request);

        assertNotNull(resultado);
        verify(usuarioService, times(1)).obtenerPorId(1L);
        verify(maquinariaRepository, times(1)).save(any(Maquinaria.class));
    }

    @Test
    void testActualizar_Exitoso() {
        MaquinariaRequest request = new MaquinariaRequest();
        request.setNombre("Maquinaria Actualizada");
        request.setDescripcion("Nueva descripción");
        request.setEstado("MANTENIMIENTO");
        request.setPropietarioId(1L);
        request.setPrecioDiario(120000.0);
        request.setCategoria("Tractores");

        when(maquinariaRepository.findById(1L)).thenReturn(Optional.of(maquinaria));
        when(usuarioService.obtenerPorId(1L)).thenReturn(propietario);
        when(maquinariaRepository.save(any(Maquinaria.class))).thenReturn(maquinaria);

        MaquinariaResponse resultado = maquinariaService.actualizar(1L, request);

        assertNotNull(resultado);
        verify(maquinariaRepository, times(1)).save(any(Maquinaria.class));
    }

    @Test
    void testEliminar_Exitoso() {
        when(maquinariaRepository.findById(1L)).thenReturn(Optional.of(maquinaria));
        doNothing().when(maquinariaRepository).delete(maquinaria);

        maquinariaService.eliminar(1L);

        verify(maquinariaRepository, times(1)).delete(maquinaria);
    }

    @Test
    void testEliminar_NoExistente() {
        when(maquinariaRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            maquinariaService.eliminar(999L);
        });
        verify(maquinariaRepository, never()).delete(any(Maquinaria.class));
    }
}

