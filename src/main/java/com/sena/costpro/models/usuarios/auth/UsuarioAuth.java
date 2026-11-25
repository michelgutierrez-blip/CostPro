package com.sena.costpro.models.usuarios.auth;

import com.sena.costpro.models.usuarios.Usuario;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Table (name = "usuarios_auth")
@Getter @Setter 
@NoArgsConstructor 
@AllArgsConstructor 
@Builder 
public class UsuarioAuth {
    @Id
    private Long id;

    // Realcion con Usuario es decir el perfil
    @MapsId // permite que usuarioAuth comparta identificador con Usuario
    @OneToOne(fetch = FetchType.LAZY) // Cada Usuario tiene un unico registro de atenticación
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    //Credenciales de acceso 
    @Column (name = "username", nullable = false, unique = true, length = 80)
    private String user;

    
}
