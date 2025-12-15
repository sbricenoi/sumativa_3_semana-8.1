package com.duoc.maquinaria.controller;

import com.duoc.maquinaria.dto.ApiResponse;
import com.duoc.maquinaria.dto.ReservaRequest;
import com.duoc.maquinaria.dto.ReservaResponse;
import com.duoc.maquinaria.model.Reserva;
import com.duoc.maquinaria.service.ReservaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

/**
 * Controlador REST para gestión de reservas
 */
@RestController
@RequestMapping("/api/reservas")
@CrossOrigin(origins = {"http://localhost:4200", "http://localhost:80"})
public class ReservaController {

    @Autowired
    private ReservaService reservaService;

    /**
     * Obtiene todas las reservas (solo ADMIN)
     */
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<ReservaResponse>>> obtenerTodas() {
        String traceId = UUID.randomUUID().toString();
        List<ReservaResponse> reservas = reservaService.obtenerTodas();
        ApiResponse<List<ReservaResponse>> response = ApiResponse.success(
                traceId, reservas, "Reservas obtenidas exitosamente");
        return ResponseEntity.ok(response);
    }

    /**
     * Obtiene las reservas del usuario autenticado
     */
    @GetMapping("/mis-reservas")
    public ResponseEntity<ApiResponse<List<ReservaResponse>>> obtenerMisReservas(Authentication authentication) {
        String traceId = UUID.randomUUID().toString();
        String username = authentication.getName();
        List<ReservaResponse> reservas = reservaService.obtenerPorUsuario(username);
        ApiResponse<List<ReservaResponse>> response = ApiResponse.success(
                traceId, reservas, "Reservas del usuario obtenidas exitosamente");
        return ResponseEntity.ok(response);
    }

    /**
     * Obtiene una reserva por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ReservaResponse>> obtenerPorId(@PathVariable Long id) {
        String traceId = UUID.randomUUID().toString();
        ReservaResponse reserva = reservaService.obtenerPorId(id);
        ApiResponse<ReservaResponse> response = ApiResponse.success(
                traceId, reserva, "Reserva obtenida exitosamente");
        return ResponseEntity.ok(response);
    }

    /**
     * Crea una nueva reserva
     */
    @PostMapping
    public ResponseEntity<ApiResponse<ReservaResponse>> crear(
            @Valid @RequestBody ReservaRequest request, Authentication authentication) {
        String traceId = UUID.randomUUID().toString();
        String username = authentication.getName();
        ReservaResponse reserva = reservaService.crear(request, username);
        ApiResponse<ReservaResponse> response = ApiResponse.success(
                traceId, reserva, "Reserva creada exitosamente");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Actualiza el estado de una reserva
     */
    @PatchMapping("/{id}/estado")
    @PreAuthorize("hasAnyRole('ADMIN', 'OWNER')")
    public ResponseEntity<ApiResponse<ReservaResponse>> actualizarEstado(
            @PathVariable Long id, @RequestParam String estado) {
        String traceId = UUID.randomUUID().toString();
        Reserva.EstadoReserva nuevoEstado = Reserva.EstadoReserva.valueOf(estado);
        ReservaResponse reserva = reservaService.actualizarEstado(id, nuevoEstado);
        ApiResponse<ReservaResponse> response = ApiResponse.success(
                traceId, reserva, "Estado de reserva actualizado exitosamente");
        return ResponseEntity.ok(response);
    }

    /**
     * Elimina una reserva
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'OWNER')")
    public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Long id) {
        String traceId = UUID.randomUUID().toString();
        reservaService.eliminar(id);
        ApiResponse<Void> response = ApiResponse.success(traceId, null, "Reserva eliminada exitosamente");
        return ResponseEntity.ok(response);
    }
}

