package com.duoc.maquinaria.repository;

import com.duoc.maquinaria.model.Maquinaria;
import com.duoc.maquinaria.model.Reserva;
import com.duoc.maquinaria.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * Repositorio para la entidad Reserva
 */
@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {
    
    /**
     * Busca todas las reservas de un usuario
     */
    List<Reserva> findByUsuario(Usuario usuario);
    
    /**
     * Busca todas las reservas de una maquinaria
     */
    List<Reserva> findByMaquinaria(Maquinaria maquinaria);
    
    /**
     * Busca reservas por estado
     */
    List<Reserva> findByEstadoReserva(Reserva.EstadoReserva estadoReserva);
    
    /**
     * Verifica si existe una reserva activa para una maquinaria en un rango de fechas
     */
    @Query("SELECT COUNT(r) > 0 FROM Reserva r WHERE r.maquinaria.id = :maquinariaId " +
           "AND r.estadoReserva IN ('CONFIRMADA', 'ACTIVA') " +
           "AND ((r.fechaInicio <= :fechaFin AND r.fechaFin >= :fechaInicio))")
    boolean existsReservaActivaEnRango(@Param("maquinariaId") Long maquinariaId,
                                       @Param("fechaInicio") LocalDate fechaInicio,
                                       @Param("fechaFin") LocalDate fechaFin);
    
    /**
     * Busca reservas de un usuario por estado
     */
    List<Reserva> findByUsuarioAndEstadoReserva(Usuario usuario, Reserva.EstadoReserva estadoReserva);
}

