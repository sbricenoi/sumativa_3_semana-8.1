package com.duoc.maquinaria.controller;

import com.duoc.maquinaria.dto.LoginRequest;
import com.duoc.maquinaria.dto.LoginResponse;
import com.duoc.maquinaria.security.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

/**
 * Controlador para autenticación y autorización
 */
@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = {"http://localhost:4200", "http://localhost:80"})
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    /**
     * Endpoint de login
     */
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        // Autenticar usuario
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        // Obtener detalles del usuario
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        
        // Generar token JWT
        String token = jwtUtil.generateToken(userDetails);
        
        // Obtener rol del usuario
        String rol = userDetails.getAuthorities().stream()
                .findFirst()
                .map(GrantedAuthority::getAuthority)
                .orElse("ROLE_USER")
                .replace("ROLE_", "");

        // Crear respuesta
        LoginResponse.TokenData tokenData = new LoginResponse.TokenData(
                token, "Bearer", userDetails.getUsername(), rol
        );
        
        LoginResponse response = new LoginResponse(
                UUID.randomUUID().toString(),
                "200",
                "Login exitoso",
                tokenData
        );

        return ResponseEntity.ok(response);
    }
}

