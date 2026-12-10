package com.sena.costpro.models.auth;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.PrePersist;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Table(name = "usuarios_auth_roles")
@Getter @Setter 
@NoArgsConstructor 
@AllArgsConstructor 
@Builder 
public class UsuarioAuthRol {

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    // Relacion con UsuarioAuth
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn (name = "usuario_auth_id", nullable = false)
    private UsuarioAuth usuarioAuth;

    // Relacion con Rol
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rol_id", nullable = false)
    private Rol rol;

    // Estado de la asignacion 
    @Builder.Default
    @Column(name = "activo", nullable = false)
    private boolean activo = true;

    // Fecha en que se asigno el rol
    @Column(name = "fecha_asignacion", nullable = false)
    private LocalDateTime fechaAsignacion;

    // Fecha en que se retiro el rol 
    @Column(name = "fecha_revocacion")
    private LocalDateTime fechaRevocacion;

    // Motivo u observacion sobre la asignacion o retiro 
        @Column(name = "observacion", length = 250)
    private String observacion;

    // Llena la fecha de asignación automáticamente al guardar
    @PrePersist
    protected void alCrear() {
        if (this.fechaAsignacion == null) {
            this.fechaAsignacion = LocalDateTime.now();
        }
    }
}