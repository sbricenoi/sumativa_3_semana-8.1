package com.duoc.maquinaria.controller;

import com.duoc.maquinaria.dto.ReservaRequest;
import com.duoc.maquinaria.dto.ReservaResponse;
import com.duoc.maquinaria.model.Reserva;
import com.duoc.maquinaria.service.ReservaService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class ReservaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private ReservaService reservaService;

    private ReservaResponse reservaResponse;

    @BeforeEach
    void setUp() {
        reservaResponse = new ReservaResponse();
        reservaResponse.setId(1L);
        reservaResponse.setMaquinariaId(1L);
        reservaResponse.setMaquinariaNombre("Tractor Test");
        reservaResponse.setUsuarioId(1L);
        reservaResponse.setUsuarioUsername("testuser");
        reservaResponse.setFechaInicio(LocalDate.now().plusDays(1));
        reservaResponse.setFechaFin(LocalDate.now().plusDays(3));
        reservaResponse.setEstadoReserva("PENDIENTE");
        reservaResponse.setMontoTotal(300000.0);
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void testObtenerTodas_ComoAdmin() throws Exception {
        List<ReservaResponse> reservas = Arrays.asList(reservaResponse);
        when(reservaService.obtenerTodas()).thenReturn(reservas);

        mockMvc.perform(get("/api/reservas"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data[0].maquinariaNombre").value("Tractor Test"));
    }

    @Test
    @WithMockUser(roles = "USER")
    void testObtenerTodas_ComoUsuario() throws Exception {
        mockMvc.perform(get("/api/reservas"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(username = "testuser", roles = "USER")
    void testObtenerMisReservas() throws Exception {
        List<ReservaResponse> reservas = Arrays.asList(reservaResponse);
        when(reservaService.obtenerPorUsuario("testuser")).thenReturn(reservas);

        mockMvc.perform(get("/api/reservas/mis-reservas"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data[0].usuarioUsername").value("testuser"));
    }

    @Test
    @WithMockUser(roles = "USER")
    void testObtenerPorId() throws Exception {
        when(reservaService.obtenerPorId(1L)).thenReturn(reservaResponse);

        mockMvc.perform(get("/api/reservas/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(1));
    }

    @Test
    @WithMockUser(username = "testuser", roles = "USER")
    void testCrear_Exitoso() throws Exception {
        ReservaRequest request = new ReservaRequest();
        request.setMaquinariaId(1L);
        request.setFechaInicio(LocalDate.now().plusDays(1));
        request.setFechaFin(LocalDate.now().plusDays(3));

        when(reservaService.crear(any(), eq("testuser"))).thenReturn(reservaResponse);

        mockMvc.perform(post("/api/reservas")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.code").value("200"))
                .andExpect(jsonPath("$.message").value("Reserva creada exitosamente"));
    }

    @Test
    void testCrear_SinAutenticacion() throws Exception {
        ReservaRequest request = new ReservaRequest();
        request.setMaquinariaId(1L);
        request.setFechaInicio(LocalDate.now().plusDays(1));
        request.setFechaFin(LocalDate.now().plusDays(3));

        mockMvc.perform(post("/api/reservas")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void testActualizarEstado() throws Exception {
        when(reservaService.actualizarEstado(eq(1L), eq(Reserva.EstadoReserva.CONFIRMADA)))
                .thenReturn(reservaResponse);

        mockMvc.perform(patch("/api/reservas/1/estado")
                .param("estado", "CONFIRMADA"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Estado de reserva actualizado exitosamente"));
    }

    @Test
    @WithMockUser(roles = "OWNER")
    void testEliminar() throws Exception {
        doNothing().when(reservaService).eliminar(1L);

        mockMvc.perform(delete("/api/reservas/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Reserva eliminada exitosamente"));
    }
}

