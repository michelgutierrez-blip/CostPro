package com.sena.costpro.dtos.auth;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Respuesta de autenticación exitosa")
public class LoginResponseDto {
    
    @Schema(description = "Identificador del usuario", example = "1")
    private Long id;

    @Schema(description = "Nombre de usuario autenticado", example = "juan@correo.com")
    private String user;

    @Schema(description = "Nombres y apellidos del usuario", example = "Juan Lopez")
    private String nombreCompleto;

    @Schema(description = "Roles activos del usuario", example = "[\"ROLE_CLIENTE\"]")
    private List<String> roles;

    @Schema(description = "Token JWT de acceso", example = "eyJhbGciOiJIUzI1NiJ9...")
    private String token;

}
