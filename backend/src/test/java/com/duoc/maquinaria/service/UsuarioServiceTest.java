package com.duoc.maquinaria.service;

import com.duoc.maquinaria.exception.ResourceNotFoundException;
import com.duoc.maquinaria.model.Usuario;
import com.duoc.maquinaria.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UsuarioService usuarioService;

    private Usuario usuario;

    @BeforeEach
    void setUp() {
        usuario = new Usuario();
        usuario.setId(1L);
        usuario.setUsername("testuser");
        usuario.setPassword("password123");
        usuario.setRol(Usuario.Rol.USER);
        usuario.setNombre("Test User");
        usuario.setEmail("test@example.com");
    }

    @Test
    void testObtenerTodos() {
        List<Usuario> usuarios = Arrays.asList(usuario);
        when(usuarioRepository.findAll()).thenReturn(usuarios);

        List<Usuario> resultado = usuarioService.obtenerTodos();

        assertEquals(1, resultado.size());
        assertEquals("testuser", resultado.get(0).getUsername());
        verify(usuarioRepository, times(1)).findAll();
    }

    @Test
    void testObtenerPorId_Existente() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));

        Usuario resultado = usuarioService.obtenerPorId(1L);

        assertNotNull(resultado);
        assertEquals("testuser", resultado.getUsername());
        verify(usuarioRepository, times(1)).findById(1L);
    }

    @Test
    void testObtenerPorId_NoExistente() {
        when(usuarioRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            usuarioService.obtenerPorId(999L);
        });
        verify(usuarioRepository, times(1)).findById(999L);
    }

    @Test
    void testObtenerPorUsername_Existente() {
        when(usuarioRepository.findByUsername("testuser")).thenReturn(Optional.of(usuario));

        Usuario resultado = usuarioService.obtenerPorUsername("testuser");

        assertNotNull(resultado);
        assertEquals("testuser", resultado.getUsername());
        verify(usuarioRepository, times(1)).findByUsername("testuser");
    }

    @Test
    void testObtenerPorUsername_NoExistente() {
        when(usuarioRepository.findByUsername("noexiste")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            usuarioService.obtenerPorUsername("noexiste");
        });
        verify(usuarioRepository, times(1)).findByUsername("noexiste");
    }

    @Test
    void testCrear_Exitoso() {
        when(usuarioRepository.existsByUsername("testuser")).thenReturn(false);
        when(passwordEncoder.encode("password123")).thenReturn("encodedPassword");
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);

        Usuario resultado = usuarioService.crear(usuario);

        assertNotNull(resultado);
        verify(passwordEncoder, times(1)).encode("password123");
        verify(usuarioRepository, times(1)).save(any(Usuario.class));
    }

    @Test
    void testCrear_UsernameExistente() {
        when(usuarioRepository.existsByUsername("testuser")).thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> {
            usuarioService.crear(usuario);
        });
        verify(usuarioRepository, never()).save(any(Usuario.class));
    }

    @Test
    void testActualizar_Exitoso() {
        Usuario usuarioActualizado = new Usuario();
        usuarioActualizado.setNombre("Nuevo Nombre");
        usuarioActualizado.setEmail("nuevo@example.com");
        usuarioActualizado.setRol(Usuario.Rol.ADMIN);
        usuarioActualizado.setPassword("newpassword");

        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(passwordEncoder.encode("newpassword")).thenReturn("encodedNewPassword");
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);

        Usuario resultado = usuarioService.actualizar(1L, usuarioActualizado);

        assertNotNull(resultado);
        verify(passwordEncoder, times(1)).encode("newpassword");
        verify(usuarioRepository, times(1)).save(any(Usuario.class));
    }

    @Test
    void testEliminar_Exitoso() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        doNothing().when(usuarioRepository).delete(usuario);

        usuarioService.eliminar(1L);

        verify(usuarioRepository, times(1)).delete(usuario);
    }

    @Test
    void testEliminar_NoExistente() {
        when(usuarioRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            usuarioService.eliminar(999L);
        });
        verify(usuarioRepository, never()).delete(any(Usuario.class));
    }
}

