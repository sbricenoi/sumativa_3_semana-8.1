package com.duoc.maquinaria.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para la creación y actualización de maquinaria
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MaquinariaRequest {

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    private String descripcion;

    @NotBlank(message = "El estado es obligatorio")
    private String estado;

    @NotNull(message = "El propietario es obligatorio")
    private Long propietarioId;

    @NotNull(message = "El precio diario es obligatorio")
    @Positive(message = "El precio debe ser positivo")
    private Double precioDiario;

    private String categoria;
}

