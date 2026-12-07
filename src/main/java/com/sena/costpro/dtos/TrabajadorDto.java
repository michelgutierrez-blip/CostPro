package com.sena.costpro.dtos;

import java.time.LocalDate;
import java.time.LocalTime;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@AllArgsConstructor
@SuperBuilder
@NoArgsConstructor
public class TrabajadorDto extends UsuarioDto{

 private LocalDate fechaIngreso;
 private LocalTime horasTrabajadas;
 private Integer salario;
 private LocalDate fechaContratacion; 
 private Byte rolId;
}
