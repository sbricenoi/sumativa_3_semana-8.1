package com.duoc.maquinaria.controller;

import com.duoc.maquinaria.dto.ApiResponse;
import com.duoc.maquinaria.dto.MaquinariaRequest;
import com.duoc.maquinaria.dto.MaquinariaResponse;
import com.duoc.maquinaria.service.MaquinariaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

/**
 * Controlador REST para gestión de maquinaria
 */
@RestController
@RequestMapping("/api/maquinarias")
@CrossOrigin(origins = {"http://localhost:4200", "http://localhost:80"})
public class MaquinariaController {

    @Autowired
    private MaquinariaService maquinariaService;

    /**
     * Obtiene todas las maquinarias
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<MaquinariaResponse>>> obtenerTodas() {
        String traceId = UUID.randomUUID().toString();
        List<MaquinariaResponse> maquinarias = maquinariaService.obtenerTodas();
        ApiResponse<List<MaquinariaResponse>> response = ApiResponse.success(
                traceId, maquinarias, "Maquinarias obtenidas exitosamente");
        return ResponseEntity.ok(response);
    }

    /**
     * Obtiene una maquinaria por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<MaquinariaResponse>> obtenerPorId(@PathVariable Long id) {
        String traceId = UUID.randomUUID().toString();
        MaquinariaResponse maquinaria = maquinariaService.obtenerPorId(id);
        ApiResponse<MaquinariaResponse> response = ApiResponse.success(
                traceId, maquinaria, "Maquinaria obtenida exitosamente");
        return ResponseEntity.ok(response);
    }

    /**
     * Obtiene maquinarias disponibles
     */
    @GetMapping("/disponibles")
    public ResponseEntity<ApiResponse<List<MaquinariaResponse>>> obtenerDisponibles() {
        String traceId = UUID.randomUUID().toString();
        List<MaquinariaResponse> maquinarias = maquinariaService.obtenerDisponibles();
        ApiResponse<List<MaquinariaResponse>> response = ApiResponse.success(
                traceId, maquinarias, "Maquinarias disponibles obtenidas exitosamente");
        return ResponseEntity.ok(response);
    }

    /**
     * Crea una nueva maquinaria
     */
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'OWNER')")
    public ResponseEntity<ApiResponse<MaquinariaResponse>> crear(@Valid @RequestBody MaquinariaRequest request) {
        String traceId = UUID.randomUUID().toString();
        MaquinariaResponse maquinaria = maquinariaService.crear(request);
        ApiResponse<MaquinariaResponse> response = ApiResponse.success(
                traceId, maquinaria, "Maquinaria creada exitosamente");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Actualiza una maquinaria existente
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'OWNER')")
    public ResponseEntity<ApiResponse<MaquinariaResponse>> actualizar(
            @PathVariable Long id, @Valid @RequestBody MaquinariaRequest request) {
        String traceId = UUID.randomUUID().toString();
        MaquinariaResponse maquinaria = maquinariaService.actualizar(id, request);
        ApiResponse<MaquinariaResponse> response = ApiResponse.success(
                traceId, maquinaria, "Maquinaria actualizada exitosamente");
        return ResponseEntity.ok(response);
    }

    /**
     * Elimina una maquinaria
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'OWNER')")
    public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Long id) {
        String traceId = UUID.randomUUID().toString();
        maquinariaService.eliminar(id);
        ApiResponse<Void> response = ApiResponse.success(traceId, null, "Maquinaria eliminada exitosamente");
        return ResponseEntity.ok(response);
    }
}

