package com.sena.costpro.models.usuarios;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;



@Entity
@Table (name = "trabajadores")
@PrimaryKeyJoinColumn (name = "Trabajador_id")
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class Trabajador extends Usuario {

    @Column (name= "fecha_ingreso", nullable=false)
    private LocalDate fechaIngreso;

    @Column (name="horas_trabajadas", nullable=false)
    private LocalTime horasTrabajadas;

    @Column (name="salario", nullable=false)
    private Integer salario;

    @Column (name="fecha_contratacion", nullable=false)
    private LocalDate fechaContratacion;

}
