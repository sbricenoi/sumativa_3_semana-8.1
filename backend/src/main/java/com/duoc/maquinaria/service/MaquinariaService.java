package com.duoc.maquinaria.service;

import com.duoc.maquinaria.dto.MaquinariaRequest;
import com.duoc.maquinaria.dto.MaquinariaResponse;
import com.duoc.maquinaria.exception.ResourceNotFoundException;
import com.duoc.maquinaria.model.Maquinaria;
import com.duoc.maquinaria.model.Usuario;
import com.duoc.maquinaria.repository.MaquinariaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio para la gestión de maquinaria
 */
@Service
@Transactional
public class MaquinariaService {

    @Autowired
    private MaquinariaRepository maquinariaRepository;

    @Autowired
    private UsuarioService usuarioService;

    /**
     * Obtiene todas las maquinarias
     */
    public List<MaquinariaResponse> obtenerTodas() {
        return maquinariaRepository.findAll().stream()
                .map(this::convertirAResponse)
                .collect(Collectors.toList());
    }

    /**
     * Obtiene una maquinaria por su ID
     */
    public MaquinariaResponse obtenerPorId(Long id) {
        Maquinaria maquinaria = maquinariaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Maquinaria no encontrada con ID: " + id));
        return convertirAResponse(maquinaria);
    }

    /**
     * Obtiene maquinarias disponibles
     */
    public List<MaquinariaResponse> obtenerDisponibles() {
        return maquinariaRepository.findByEstado(Maquinaria.Estado.DISPONIBLE).stream()
                .map(this::convertirAResponse)
                .collect(Collectors.toList());
    }

    /**
     * Crea una nueva maquinaria
     */
    public MaquinariaResponse crear(MaquinariaRequest request) {
        Usuario propietario = usuarioService.obtenerPorId(request.getPropietarioId());
        
        Maquinaria maquinaria = new Maquinaria();
        maquinaria.setNombre(request.getNombre());
        maquinaria.setDescripcion(request.getDescripcion());
        maquinaria.setEstado(Maquinaria.Estado.valueOf(request.getEstado()));
        maquinaria.setPropietario(propietario);
        maquinaria.setPrecioDiario(request.getPrecioDiario());
        maquinaria.setCategoria(request.getCategoria());
        
        Maquinaria guardada = maquinariaRepository.save(maquinaria);
        return convertirAResponse(guardada);
    }

    /**
     * Actualiza una maquinaria existente
     */
    public MaquinariaResponse actualizar(Long id, MaquinariaRequest request) {
        Maquinaria maquinaria = maquinariaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Maquinaria no encontrada con ID: " + id));
        
        maquinaria.setNombre(request.getNombre());
        maquinaria.setDescripcion(request.getDescripcion());
        maquinaria.setEstado(Maquinaria.Estado.valueOf(request.getEstado()));
        maquinaria.setPrecioDiario(request.getPrecioDiario());
        maquinaria.setCategoria(request.getCategoria());
        
        if (request.getPropietarioId() != null) {
            Usuario propietario = usuarioService.obtenerPorId(request.getPropietarioId());
            maquinaria.setPropietario(propietario);
        }
        
        Maquinaria actualizada = maquinariaRepository.save(maquinaria);
        return convertirAResponse(actualizada);
    }

    /**
     * Elimina una maquinaria
     */
    public void eliminar(Long id) {
        Maquinaria maquinaria = maquinariaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Maquinaria no encontrada con ID: " + id));
        maquinariaRepository.delete(maquinaria);
    }

    /**
     * Convierte una entidad Maquinaria a MaquinariaResponse
     */
    private MaquinariaResponse convertirAResponse(Maquinaria maquinaria) {
        MaquinariaResponse response = new MaquinariaResponse();
        response.setId(maquinaria.getId());
        response.setNombre(maquinaria.getNombre());
        response.setDescripcion(maquinaria.getDescripcion());
        response.setEstado(maquinaria.getEstado().name());
        response.setPropietarioId(maquinaria.getPropietario().getId());
        response.setPropietarioNombre(maquinaria.getPropietario().getNombre());
        response.setPrecioDiario(maquinaria.getPrecioDiario());
        response.setCategoria(maquinaria.getCategoria());
        return response;
    }
}

