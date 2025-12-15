package com.duoc.maquinaria.controller;

import com.duoc.maquinaria.dto.MaquinariaRequest;
import com.duoc.maquinaria.dto.MaquinariaResponse;
import com.duoc.maquinaria.service.MaquinariaService;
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
class MaquinariaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private MaquinariaService maquinariaService;

    private MaquinariaResponse maquinariaResponse;

    @BeforeEach
    void setUp() {
        maquinariaResponse = new MaquinariaResponse();
        maquinariaResponse.setId(1L);
        maquinariaResponse.setNombre("Tractor Test");
        maquinariaResponse.setDescripcion("Tractor de prueba");
        maquinariaResponse.setEstado("DISPONIBLE");
        maquinariaResponse.setPropietarioId(1L);
        maquinariaResponse.setPropietarioNombre("Propietario Test");
        maquinariaResponse.setPrecioDiario(100000.0);
        maquinariaResponse.setCategoria("Tractores");
    }

    @Test
    void testObtenerTodas_SinAutenticacion() throws Exception {
        List<MaquinariaResponse> maquinarias = Arrays.asList(maquinariaResponse);
        when(maquinariaService.obtenerTodas()).thenReturn(maquinarias);

        mockMvc.perform(get("/api/maquinarias"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value("200"))
                .andExpect(jsonPath("$.data[0].nombre").value("Tractor Test"));
    }

    @Test
    void testObtenerPorId() throws Exception {
        when(maquinariaService.obtenerPorId(1L)).thenReturn(maquinariaResponse);

        mockMvc.perform(get("/api/maquinarias/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.nombre").value("Tractor Test"));
    }

    @Test
    void testObtenerDisponibles() throws Exception {
        List<MaquinariaResponse> disponibles = Arrays.asList(maquinariaResponse);
        when(maquinariaService.obtenerDisponibles()).thenReturn(disponibles);

        mockMvc.perform(get("/api/maquinarias/disponibles"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data[0].estado").value("DISPONIBLE"));
    }

    @Test
    @WithMockUser(roles = "OWNER")
    void testCrear_ConAutenticacion() throws Exception {
        MaquinariaRequest request = new MaquinariaRequest();
        request.setNombre("Nueva Maquinaria");
        request.setDescripcion("Descripción");
        request.setEstado("DISPONIBLE");
        request.setPropietarioId(1L);
        request.setPrecioDiario(150000.0);
        request.setCategoria("Cosechadoras");

        when(maquinariaService.crear(any())).thenReturn(maquinariaResponse);

        mockMvc.perform(post("/api/maquinarias")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.code").value("200"));
    }

    @Test
    void testCrear_SinAutenticacion() throws Exception {
        MaquinariaRequest request = new MaquinariaRequest();
        request.setNombre("Nueva Maquinaria");
        request.setDescripcion("Descripción");
        request.setEstado("DISPONIBLE");
        request.setPropietarioId(1L);
        request.setPrecioDiario(150000.0);

        mockMvc.perform(post("/api/maquinarias")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void testActualizar_ConAutenticacion() throws Exception {
        MaquinariaRequest request = new MaquinariaRequest();
        request.setNombre("Maquinaria Actualizada");
        request.setDescripcion("Nueva descripción");
        request.setEstado("MANTENIMIENTO");
        request.setPropietarioId(1L);
        request.setPrecioDiario(120000.0);
        request.setCategoria("Tractores");

        when(maquinariaService.actualizar(eq(1L), any())).thenReturn(maquinariaResponse);

        mockMvc.perform(put("/api/maquinarias/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Maquinaria actualizada exitosamente"));
    }

    @Test
    @WithMockUser(roles = "OWNER")
    void testEliminar_ConAutenticacion() throws Exception {
        doNothing().when(maquinariaService).eliminar(1L);

        mockMvc.perform(delete("/api/maquinarias/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Maquinaria eliminada exitosamente"));
    }
}

