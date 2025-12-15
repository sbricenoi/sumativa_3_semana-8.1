package com.duoc.maquinaria.service;

import com.duoc.maquinaria.dto.ReservaRequest;
import com.duoc.maquinaria.dto.ReservaResponse;
import com.duoc.maquinaria.exception.BusinessException;
import com.duoc.maquinaria.exception.ResourceNotFoundException;
import com.duoc.maquinaria.model.Maquinaria;
import com.duoc.maquinaria.model.Reserva;
import com.duoc.maquinaria.model.Usuario;
import com.duoc.maquinaria.repository.MaquinariaRepository;
import com.duoc.maquinaria.repository.ReservaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReservaServiceTest {

    @Mock
    private ReservaRepository reservaRepository;

    @Mock
    private MaquinariaRepository maquinariaRepository;

    @Mock
    private UsuarioService usuarioService;

    @InjectMocks
    private ReservaService reservaService;

    private Reserva reserva;
    private Maquinaria maquinaria;
    private Usuario usuario;

    @BeforeEach
    void setUp() {
        usuario = new Usuario();
        usuario.setId(1L);
        usuario.setUsername("testuser");
        usuario.setNombre("Test User");

        Usuario propietario = new Usuario();
        propietario.setId(2L);
        propietario.setUsername("owner");
        propietario.setNombre("Owner");

        maquinaria = new Maquinaria();
        maquinaria.setId(1L);
        maquinaria.setNombre("Tractor Test");
        maquinaria.setEstado(Maquinaria.Estado.DISPONIBLE);
        maquinaria.setPropietario(propietario);
        maquinaria.setPrecioDiario(100000.0);

        reserva = new Reserva();
        reserva.setId(1L);
        reserva.setMaquinaria(maquinaria);
        reserva.setUsuario(usuario);
        reserva.setFechaInicio(LocalDate.now().plusDays(1));
        reserva.setFechaFin(LocalDate.now().plusDays(3));
        reserva.setEstadoReserva(Reserva.EstadoReserva.PENDIENTE);
        reserva.setMontoTotal(300000.0);
    }

    @Test
    void testObtenerTodas() {
        List<Reserva> reservas = Arrays.asList(reserva);
        when(reservaRepository.findAll()).thenReturn(reservas);

        List<ReservaResponse> resultado = reservaService.obtenerTodas();

        assertEquals(1, resultado.size());
        assertEquals("Tractor Test", resultado.get(0).getMaquinariaNombre());
        verify(reservaRepository, times(1)).findAll();
    }

    @Test
    void testObtenerPorId_Existente() {
        when(reservaRepository.findById(1L)).thenReturn(Optional.of(reserva));

        ReservaResponse resultado = reservaService.obtenerPorId(1L);

        assertNotNull(resultado);
        assertEquals("testuser", resultado.getUsuarioUsername());
        verify(reservaRepository, times(1)).findById(1L);
    }

    @Test
    void testObtenerPorId_NoExistente() {
        when(reservaRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            reservaService.obtenerPorId(999L);
        });
        verify(reservaRepository, times(1)).findById(999L);
    }

    @Test
    void testObtenerPorUsuario() {
        when(usuarioService.obtenerPorUsername("testuser")).thenReturn(usuario);
        when(reservaRepository.findByUsuario(usuario)).thenReturn(Arrays.asList(reserva));

        List<ReservaResponse> resultado = reservaService.obtenerPorUsuario("testuser");

        assertEquals(1, resultado.size());
        verify(usuarioService, times(1)).obtenerPorUsername("testuser");
        verify(reservaRepository, times(1)).findByUsuario(usuario);
    }

    @Test
    void testCrear_Exitoso() {
        ReservaRequest request = new ReservaRequest();
        request.setMaquinariaId(1L);
        request.setFechaInicio(LocalDate.now().plusDays(1));
        request.setFechaFin(LocalDate.now().plusDays(3));

        when(maquinariaRepository.findById(1L)).thenReturn(Optional.of(maquinaria));
        when(usuarioService.obtenerPorUsername("testuser")).thenReturn(usuario);
        when(reservaRepository.existsReservaActivaEnRango(anyLong(), any(), any())).thenReturn(false);
        when(reservaRepository.save(any(Reserva.class))).thenReturn(reserva);

        ReservaResponse resultado = reservaService.crear(request, "testuser");

        assertNotNull(resultado);
        verify(reservaRepository, times(1)).save(any(Reserva.class));
    }

    @Test
    void testCrear_FechasInvalidas() {
        ReservaRequest request = new ReservaRequest();
        request.setMaquinariaId(1L);
        request.setFechaInicio(LocalDate.now().plusDays(3));
        request.setFechaFin(LocalDate.now().plusDays(1));

        assertThrows(BusinessException.class, () -> {
            reservaService.crear(request, "testuser");
        });
        verify(reservaRepository, never()).save(any(Reserva.class));
    }

    @Test
    void testCrear_MaquinariaNoDisponible() {
        ReservaRequest request = new ReservaRequest();
        request.setMaquinariaId(1L);
        request.setFechaInicio(LocalDate.now().plusDays(1));
        request.setFechaFin(LocalDate.now().plusDays(3));

        maquinaria.setEstado(Maquinaria.Estado.MANTENIMIENTO);

        when(maquinariaRepository.findById(1L)).thenReturn(Optional.of(maquinaria));
        when(usuarioService.obtenerPorUsername("testuser")).thenReturn(usuario);

        assertThrows(BusinessException.class, () -> {
            reservaService.crear(request, "testuser");
        });
        verify(reservaRepository, never()).save(any(Reserva.class));
    }

    @Test
    void testCrear_ReservaExistente() {
        ReservaRequest request = new ReservaRequest();
        request.setMaquinariaId(1L);
        request.setFechaInicio(LocalDate.now().plusDays(1));
        request.setFechaFin(LocalDate.now().plusDays(3));

        when(maquinariaRepository.findById(1L)).thenReturn(Optional.of(maquinaria));
        when(usuarioService.obtenerPorUsername("testuser")).thenReturn(usuario);
        when(reservaRepository.existsReservaActivaEnRango(anyLong(), any(), any())).thenReturn(true);

        assertThrows(BusinessException.class, () -> {
            reservaService.crear(request, "testuser");
        });
        verify(reservaRepository, never()).save(any(Reserva.class));
    }

    @Test
    void testActualizarEstado_Confirmada() {
        when(reservaRepository.findById(1L)).thenReturn(Optional.of(reserva));
        when(maquinariaRepository.save(any(Maquinaria.class))).thenReturn(maquinaria);
        when(reservaRepository.save(any(Reserva.class))).thenReturn(reserva);

        ReservaResponse resultado = reservaService.actualizarEstado(1L, Reserva.EstadoReserva.CONFIRMADA);

        assertNotNull(resultado);
        verify(maquinariaRepository, times(1)).save(any(Maquinaria.class));
        verify(reservaRepository, times(1)).save(any(Reserva.class));
    }

    @Test
    void testActualizarEstado_Cancelada() {
        when(reservaRepository.findById(1L)).thenReturn(Optional.of(reserva));
        when(maquinariaRepository.save(any(Maquinaria.class))).thenReturn(maquinaria);
        when(reservaRepository.save(any(Reserva.class))).thenReturn(reserva);

        ReservaResponse resultado = reservaService.actualizarEstado(1L, Reserva.EstadoReserva.CANCELADA);

        assertNotNull(resultado);
        verify(maquinariaRepository, times(1)).save(any(Maquinaria.class));
        verify(reservaRepository, times(1)).save(any(Reserva.class));
    }

    @Test
    void testEliminar_Exitoso() {
        when(reservaRepository.findById(1L)).thenReturn(Optional.of(reserva));
        doNothing().when(reservaRepository).delete(reserva);

        reservaService.eliminar(1L);

        verify(reservaRepository, times(1)).delete(reserva);
    }

    @Test
    void testEliminar_NoExistente() {
        when(reservaRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            reservaService.eliminar(999L);
        });
        verify(reservaRepository, never()).delete(any(Reserva.class));
    }
}

