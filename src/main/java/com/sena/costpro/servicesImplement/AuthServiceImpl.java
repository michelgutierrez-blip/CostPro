package com.sena.costpro.servicesImplement;


import java.util.List;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.sena.costpro.dtos.auth.LoginRequestDto;
import com.sena.costpro.dtos.auth.LoginResponseDto;
import com.sena.costpro.models.auth.UsuarioAuth;
import com.sena.costpro.models.usuarios.Usuario;
import com.sena.costpro.repositoryes.UsuarioAuthRepository;
import com.sena.costpro.security.JwtService;
import com.sena.costpro.services.AuthService;
import com.sena.costpro.services.IntentosLoginService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final UsuarioAuthRepository usuarioAuthRepository;
    private final JwtService jwtService;
    private final IntentosLoginService intentosLoginService;

    @Override
    public LoginResponseDto login(LoginRequestDto dto) {

        Authentication autenticacion;

        // ==================================================
        // 1. AUTENTICAR AL USUARIO
        // ==================================================

        try {

            autenticacion = authenticationManager.authenticate(

                    new UsernamePasswordAuthenticationToken(
                            dto.getUsername(),
                            dto.getPassword()));

        } catch (BadCredentialsException ex) {

            // Registrar el intento fallido en la base de datos
            intentosLoginService.registrarIntentoFallido(
                    dto.getUsername());

            // Propagar la excepción al GlobalExceptionHandler
            throw ex;
        }

        // ==================================================
        // 2. REINICIAR LOS INTENTOS FALLIDOS
        // ==================================================

        intentosLoginService.reiniciarIntentos(
                autenticacion.getName());

        // ==================================================
        // 3. RECUPERAR LA INFORMACIÓN DEL USUARIO
        // ==================================================

        UsuarioAuth usuarioAuth = usuarioAuthRepository
                .findByUserWithRolesAndUsuario(
                        autenticacion.getName())
                .orElseThrow(() -> new UsernameNotFoundException(
                        "Usuario no encontrado"));

        Usuario usuario = usuarioAuth.getUsuario();

        // ==================================================
        // 4. RECUPERAR LOS ROLES AUTENTICADOS
        // ==================================================

        List<String> roles = autenticacion
                .getAuthorities()
                .stream()

                // Recuperar el nombre de cada autoridad asignada
                .map(autoridad -> autoridad.getAuthority())

                // Recuperar únicamente los roles de negocio,
                // excluyendo factores de autenticación de Spring Security
                .filter(rol -> rol != null && rol.startsWith("ROLE_"))

                // Eliminar los roles duplicados
                .distinct()

                // Convertir el resultado en una lista de String
                .toList();

        // ==================================================
        // 5. GENERAR EL TOKEN JWT
        // ==================================================

        String token = jwtService.generarToken(
                usuarioAuth.getUser());

        // ==================================================
        // 6. CONSTRUIR LA RESPUESTA
        // ==================================================

        return LoginResponseDto.builder()
                .id(usuarioAuth.getId())
                .user(usuarioAuth.getUser())
                .nombreCompleto(
                        usuario.getNom() + " " + usuario.getApe())
                .roles(roles)
                .token(token)
                .build();
        }

}
