package com.duoc.maquinaria.repository;

import com.duoc.maquinaria.model.Maquinaria;
import com.duoc.maquinaria.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio para la entidad Maquinaria
 */
@Repository
public interface MaquinariaRepository extends JpaRepository<Maquinaria, Long> {
    
    /**
     * Busca todas las maquinarias por estado
     */
    List<Maquinaria> findByEstado(Maquinaria.Estado estado);
    
    /**
     * Busca todas las maquinarias de un propietario
     */
    List<Maquinaria> findByPropietario(Usuario propietario);
    
    /**
     * Busca maquinarias por categoría
     */
    List<Maquinaria> findByCategoria(String categoria);
    
    /**
     * Busca maquinarias por nombre que contenga el texto dado
     */
    List<Maquinaria> findByNombreContainingIgnoreCase(String nombre);
}

