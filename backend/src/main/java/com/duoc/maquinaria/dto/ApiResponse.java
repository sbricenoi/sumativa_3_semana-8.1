package com.duoc.maquinaria.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO genérico para respuestas de la API
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {
    
    private String traceId;
    private String code;
    private String message;
    private T data;

    public static <T> ApiResponse<T> success(String traceId, T data, String message) {
        return new ApiResponse<>(traceId, "200", message, data);
    }

    public static <T> ApiResponse<T> error(String traceId, String code, String message) {
        return new ApiResponse<>(traceId, code, message, null);
    }
}

