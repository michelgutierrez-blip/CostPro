package com.sena.costpro.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class UsuarioDto {

    private Long id;

    @NotNull(message = "La fecha de nacimiento es obligatoria")
    @Past(message = "La fecha de nacimiento debe ser anterior a la fecha actual")
    private LocalDate fechNaci;

    @NotNull(message = "El tipo de documento es obligatorio")
    private Byte tipoDoc;

    // numDoc no puede ser nulo y debe ser positivo
    @NotNull(message = "El número de documento es obligatorio")
    @Positive(message = "El número de documento debe ser positivo")
    private String numeDoc;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 2, max = 60, message = "El nombre debe tener entre 2 y 60 caracteres")
    private String nomb;

    @NotBlank(message = "El apellido es obligatorio")
    @Size(min = 2, max = 60, message = "El apellido debe tener entre 2 y 60 caracteres")
    private String apell;

    @NotBlank(message = "La dirección es obligatoria")
    @Size(max = 120, message = "La dirección no debe superar los 120 caracteres")
    private String direc;

    @Pattern(regexp = "^[0-9+//-]+$", message = "El teléfono contiene caracteres no permitidos")
    private String tele;

    // auteticacion
    @NotBlank(message = "El nombre de usuario es obligatorio")
    // El user debe ser un correo electrónico válido
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY) // solo lectura, no se mostrará en las respuestas
    @Email(message = "El formato del correo electrónico no es válido")
    @Size(max = 80, message = "El usuario no puede superar los 80 caracteres")
    private String user;

    @NotBlank(message = "La contraseña es obligatoria")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY) // solo lectura, no se mostrará en las respuestas
    @Size(min = 8, max = 20, message = "La contraseña debe tener entre 8 y 20 caracteres")
    private String password;
}
