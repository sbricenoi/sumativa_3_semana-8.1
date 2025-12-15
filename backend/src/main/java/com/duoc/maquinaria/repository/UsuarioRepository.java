package com.duoc.maquinaria.repository;

import com.duoc.maquinaria.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio para la entidad Usuario
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
    /**
     * Busca un usuario por su username
     */
    Optional<Usuario> findByUsername(String username);
    
    /**
     * Verifica si existe un usuario con el username dado
     */
    boolean existsByUsername(String username);
    
    /**
     * Busca un usuario por su email
     */
    Optional<Usuario> findByEmail(String email);
}

