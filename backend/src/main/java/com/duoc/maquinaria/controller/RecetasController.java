package com.duoc.maquinaria.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controlador para servir la vista principal del frontend
 */
@Controller
public class RecetasController {

    /**
     * Endpoint principal accesible en /recetas
     * Redirige al index.html del frontend
     */
    @GetMapping("/recetas")
    public String recetas() {
        return "forward:/index.html";
    }
}

