package com.duoc.maquinaria.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para la respuesta de maquinaria
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MaquinariaResponse {

    private Long id;
    private String nombre;
    private String descripcion;
    private String estado;
    private String propietarioNombre;
    private Long propietarioId;
    private Double precioDiario;
    private String categoria;
}

