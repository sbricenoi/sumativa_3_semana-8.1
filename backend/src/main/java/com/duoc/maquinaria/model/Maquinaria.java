package com.duoc.maquinaria.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad que representa una maquinaria agrícola disponible para arriendo
 */
@Entity
@Table(name = "maquinarias")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Maquinaria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(length = 500)
    private String descripcion;

    @Column(nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private Estado estado;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "propietario_id", nullable = false)
    private Usuario propietario;

    @Column(nullable = false)
    private Double precioDiario;

    @Column(length = 50)
    private String categoria;

    public enum Estado {
        DISPONIBLE,
        RESERVADA,
        MANTENIMIENTO,
        NO_DISPONIBLE
    }
}

