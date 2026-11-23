package com.sena.costpro.models.usuarios;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "usuarios")
@Inheritance(strategy = InheritanceType.JOINED)
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fecha_nacimiento", nullable = false) 
    private LocalDate fecNa;

    @ManyToOne (fetch = FetchType.LAZY )
    @JoinColumn (name = "tipo_doc", nullable = false)
    private TipoDocumento tipDoc;

    @Column(name = "num_doc", nullable = false, length = 30)
    private String numDoc;

    @Column(name = "nombres", nullable = false, length = 60)
    private String nom;

    @Column(name = "apellidos", nullable = false, length = 60)
    private String ape;

    @Column(name = "direccion", nullable = false, length = 60)
    private String dir;

    @Column(name = "telefono", nullable = false, length = 60)
    private String tel;

    @Column(name = "correo", nullable = false, length = 60, unique = true)
    private String cor;

}
