package com.sena.costpro.security;

import java.time.LocalDateTime;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sena.costpro.models.auth.UsuarioAuth;
import com.sena.costpro.repositoryes.UsuarioAuthRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DetallesUsuarioService implements UserDetailsService {

    private final UsuarioAuthRepository uar;

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username)
                        throws UsernameNotFoundException {
        // 1. Consultar la cuenta, perfil y asignacion de roles
        UsuarioAuth usuario = uar
                                .findByUserWithRolesAndUsuario(username)
                                .orElseThrow(() -> new UsernameNotFoundException(
                                                "Usuario no encontrado"));
        // 2. Obtener únicamente los roles activos
                String[] roles = usuario.getRoles()
                                .stream()

                                // Verificar que la asignación exista y esté activa
                                .filter(asignacion -> asignacion != null
                                                && asignacion.isActivo())

                                // Recuperar el nombre del rol
                                .map(asignacion -> asignacion.getRol().getNombre())

                                // Eliminar roles duplicados
                                .distinct()

                                // Convertir a un arreglo de String
                                .toArray(String[]::new);
        // 3. Verificar si existe un bloqueo temporal vigente
        boolean cuentaBloqueada = usuario.getBloqueadoHasta() != null
                                && usuario.getBloqueadoHasta()
                                                .isAfter(LocalDateTime.now());

                // 4. Adaptar la entidad al modelo de Spring Security
                return User.builder()
                                .username(usuario.getUser())
                                .password(usuario.getPass())
                                .authorities(roles)
                                .accountLocked(cuentaBloqueada)
                                .accountExpired(false)
                                .credentialsExpired(false)
                                .build();
        }
}
