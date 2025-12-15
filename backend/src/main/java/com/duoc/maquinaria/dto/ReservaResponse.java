package com.duoc.maquinaria.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * DTO para la respuesta de reservas
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReservaResponse {

    private Long id;
    private Long maquinariaId;
    private String maquinariaNombre;
    private Long usuarioId;
    private String usuarioUsername;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String estadoReserva;
    private Double montoTotal;
}

