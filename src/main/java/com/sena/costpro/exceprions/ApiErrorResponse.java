package com.sena.costpro.exceprions;

import java.time.LocalDateTime;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter 
@Builder 
@AllArgsConstructor 
public class ApiErrorResponse {
    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String message;
    private String path;

    // Colección de errores asociados a los campos
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Map<String, String> errores;

}
