package com.duoc.maquinaria.service;

import com.duoc.maquinaria.dto.ReservaRequest;
import com.duoc.maquinaria.dto.ReservaResponse;
import com.duoc.maquinaria.exception.BusinessException;
import com.duoc.maquinaria.exception.ResourceNotFoundException;
import com.duoc.maquinaria.model.Maquinaria;
import com.duoc.maquinaria.model.Reserva;
import com.duoc.maquinaria.model.Usuario;
import com.duoc.maquinaria.repository.MaquinariaRepository;
import com.duoc.maquinaria.repository.ReservaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio para la gestión de reservas
 */
@Service
@Transactional
public class ReservaService {

    @Autowired
    private ReservaRepository reservaRepository;

    @Autowired
    private MaquinariaRepository maquinariaRepository;

    @Autowired
    private UsuarioService usuarioService;

    /**
     * Obtiene todas las reservas
     */
    public List<ReservaResponse> obtenerTodas() {
        return reservaRepository.findAll().stream()
                .map(this::convertirAResponse)
                .collect(Collectors.toList());
    }

    /**
     * Obtiene una reserva por su ID
     */
    public ReservaResponse obtenerPorId(Long id) {
        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reserva no encontrada con ID: " + id));
        return convertirAResponse(reserva);
    }

    /**
     * Obtiene las reservas de un usuario
     */
    public List<ReservaResponse> obtenerPorUsuario(String username) {
        Usuario usuario = usuarioService.obtenerPorUsername(username);
        return reservaRepository.findByUsuario(usuario).stream()
                .map(this::convertirAResponse)
                .collect(Collectors.toList());
    }

    /**
     * Crea una nueva reserva
     */
    public ReservaResponse crear(ReservaRequest request, String username) {
        // Validar fechas
        if (request.getFechaFin().isBefore(request.getFechaInicio())) {
            throw new BusinessException("La fecha de fin debe ser posterior a la fecha de inicio");
        }

        // Obtener maquinaria y usuario
        Maquinaria maquinaria = maquinariaRepository.findById(request.getMaquinariaId())
                .orElseThrow(() -> new ResourceNotFoundException("Maquinaria no encontrada con ID: " + request.getMaquinariaId()));
        
        Usuario usuario = usuarioService.obtenerPorUsername(username);

        // Verificar disponibilidad
        if (maquinaria.getEstado() != Maquinaria.Estado.DISPONIBLE) {
            throw new BusinessException("La maquinaria no está disponible");
        }

        // Verificar que no exista una reserva activa en el mismo rango de fechas
        boolean existeReserva = reservaRepository.existsReservaActivaEnRango(
                maquinaria.getId(), request.getFechaInicio(), request.getFechaFin());
        
        if (existeReserva) {
            throw new BusinessException("La maquinaria ya tiene una reserva activa en las fechas seleccionadas");
        }

        // Calcular monto total
        long dias = ChronoUnit.DAYS.between(request.getFechaInicio(), request.getFechaFin()) + 1;
        Double montoTotal = dias * maquinaria.getPrecioDiario();

        // Crear reserva
        Reserva reserva = new Reserva();
        reserva.setMaquinaria(maquinaria);
        reserva.setUsuario(usuario);
        reserva.setFechaInicio(request.getFechaInicio());
        reserva.setFechaFin(request.getFechaFin());
        reserva.setEstadoReserva(Reserva.EstadoReserva.PENDIENTE);
        reserva.setMontoTotal(montoTotal);

        Reserva guardada = reservaRepository.save(reserva);
        return convertirAResponse(guardada);
    }

    /**
     * Actualiza el estado de una reserva
     */
    public ReservaResponse actualizarEstado(Long id, Reserva.EstadoReserva nuevoEstado) {
        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reserva no encontrada con ID: " + id));
        
        reserva.setEstadoReserva(nuevoEstado);
        
        // Si se confirma o activa, actualizar estado de la maquinaria
        if (nuevoEstado == Reserva.EstadoReserva.CONFIRMADA || nuevoEstado == Reserva.EstadoReserva.ACTIVA) {
            reserva.getMaquinaria().setEstado(Maquinaria.Estado.RESERVADA);
            maquinariaRepository.save(reserva.getMaquinaria());
        }
        
        // Si se completa o cancela, liberar la maquinaria
        if (nuevoEstado == Reserva.EstadoReserva.COMPLETADA || nuevoEstado == Reserva.EstadoReserva.CANCELADA) {
            reserva.getMaquinaria().setEstado(Maquinaria.Estado.DISPONIBLE);
            maquinariaRepository.save(reserva.getMaquinaria());
        }
        
        Reserva actualizada = reservaRepository.save(reserva);
        return convertirAResponse(actualizada);
    }

    /**
     * Elimina una reserva
     */
    public void eliminar(Long id) {
        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reserva no encontrada con ID: " + id));
        reservaRepository.delete(reserva);
    }

    /**
     * Convierte una entidad Reserva a ReservaResponse
     */
    private ReservaResponse convertirAResponse(Reserva reserva) {
        ReservaResponse response = new ReservaResponse();
        response.setId(reserva.getId());
        response.setMaquinariaId(reserva.getMaquinaria().getId());
        response.setMaquinariaNombre(reserva.getMaquinaria().getNombre());
        response.setUsuarioId(reserva.getUsuario().getId());
        response.setUsuarioUsername(reserva.getUsuario().getUsername());
        response.setFechaInicio(reserva.getFechaInicio());
        response.setFechaFin(reserva.getFechaFin());
        response.setEstadoReserva(reserva.getEstadoReserva().name());
        response.setMontoTotal(reserva.getMontoTotal());
        return response;
    }
}

