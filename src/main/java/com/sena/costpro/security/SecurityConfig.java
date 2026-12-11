package com.sena.costpro.security;

import java.util.List;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import jakarta.servlet.DispatcherType;
import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final DetallesUsuarioService detallesUsuarioService;
    private final PasswordEncoder passwordEncoder;
    private final JwtFilter jwtFilter;
    private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;
    private final JwtAccessDeniedHandler jwtAccessDeniedHandler;


    // ==================================================
        // 1. CONFIGURACIÓN DE LA CADENA DE SEGURIDAD
        // ==================================================

        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http)
                        throws Exception {

                http

                                // Configuración de CORS
                                .cors(cors -> cors
                                                .configurationSource(corsConfigurationSource()))

                                // Se utilizan expresiones lambda explícitas para
                                // evitar advertencias asociadas a referencias de métodos
                                // durante el análisis estático de nulabilidad.

                                // Desactivar CSRF para autenticación Bearer
                                .csrf(csrf -> csrf.disable())

                                // Desactivar formulario de inicio de sesión
                                .formLogin(form -> form.disable())

                                // Desactivar autenticación HTTP Basic
                                .httpBasic(basic -> basic.disable())

                                // Desactivar cierre de sesión basado en sesión HTTP
                                .logout(logout -> logout.disable())

                                // Desactivar almacenamiento de solicitudes en sesión
                                .requestCache(cache -> cache.disable())

                                // No utilizar sesiones HTTP para la autenticación
                                .sessionManagement(session -> session
                                                .sessionCreationPolicy(
                                                                SessionCreationPolicy.STATELESS))

                                // Configurar los manejadores de excepciones
                                .exceptionHandling(excepciones -> excepciones

                                                .authenticationEntryPoint(
                                                                jwtAuthenticationEntryPoint)

                                                .accessDeniedHandler(
                                                                jwtAccessDeniedHandler))

                                // Registrar el proveedor de autenticación
                                .authenticationProvider(authenticationProvider())

                                // ==========================================
                                // REGLAS DE AUTORIZACIÓN
                                // ==========================================

                                .authorizeHttpRequests(auth -> auth

                                                // Permitir el procesamiento interno de errores
                                                // generados durante la ejecución de la aplicación
                                                .dispatcherTypeMatchers(DispatcherType.ERROR)
                                                .permitAll()

                                                // ----------------------------------
                                                // DOCUMENTACIÓN SWAGGER
                                                // ----------------------------------

                                                .requestMatchers(
                                                                "/swagger-ui.html",
                                                                "/swagger-ui/**",
                                                                "/v3/api-docs",
                                                                "/v3/api-docs/**",
                                                                "/v3/api-docs.yaml")
                                                .permitAll()

                                                // ----------------------------------
                                                // RUTAS PÚBLICAS
                                                // ----------------------------------

                                                .requestMatchers(
                                                                HttpMethod.POST,
                                                                "/auth/login",
                                                                "/api/clientes/crear")
                                                .permitAll()

                                                // ----------------------------------
                                                // GESTIÓN DE CLIENTES
                                                // ----------------------------------

                                                // Consultar clientes
                                                .requestMatchers(
                                                                HttpMethod.GET,
                                                                "/api/clientes",
                                                                "/api/clientes/**")
                                                .hasAnyAuthority(
                                                                "ROLE_ADMIN",
                                                                "ROLE_TRABAJADOR",
                                                                "ROLE_CLIENTE")

                                                // Buscar clientes mediante POST
                                                .requestMatchers(
                                                                HttpMethod.POST,
                                                                "/api/clientes/buscar")
                                                .hasAnyAuthority(
                                                                "ROLE_ADMIN",
                                                                "ROLE_TRABAJADOR",
                                                                "ROLE_CLIENTE")

                                                // Actualizar clientes
                                                .requestMatchers(
                                                                HttpMethod.PUT,
                                                                "/api/clientes/**")
                                                .hasAnyAuthority(
                                                                "ROLE_ADMIN",
                                                                "ROLE_TRABAJADOR")

                                                // Eliminar clientes
                                                .requestMatchers(
                                                                HttpMethod.DELETE,
                                                                "/api/clientes/**")
                                                .hasAuthority("ROLE_ADMIN")

                                                // ----------------------------------
                                                // GESTIÓN DE TRABAJADORES
                                                // ----------------------------------

                                                .requestMatchers(
                                                                "/api/trabajadores",
                                                                "/api/trabajadores/**")
                                                .hasAuthority("ROLE_ADMIN")

                                                                                                // ----------------------------------
                                                // GESTIÓN DE USUARIOS
                                                // ----------------------------------

                                                .requestMatchers(
                                                                "/api/usuario",
                                                                "/api/usuario/**")
                                                .hasAuthority("ROLE_ADMIN")

                                                
                                                
                                                // ----------------------------------
                                                // CATÁLOGO DE PRODUCTOS Y CATEGORÍAS ACTIVAS
                                                // ----------------------------------

                                                .requestMatchers(
                                                        HttpMethod.GET,
                                                        "/api/productos/activos",
                                                        "/api/categorias/activas")
                                                .hasAnyAuthority(
                                                        "ROLE_ADMIN",
                                                        "ROLE_TRABAJADOR",
                                                        "ROLE_CLIENTE")

                                                
// ----------------------------------
// PEDIDOS DEL CLIENTE AUTENTICADO
// ----------------------------------

.requestMatchers(
        HttpMethod.GET,
        "/api/pedidos/mis-pedidos")
.hasAuthority("ROLE_CLIENTE")



                                                                                                // ----------------------------------
                                                                                                // ----------------------------------
                                                // INVENTARIO, PROVEEDORES, VENTAS Y PRODUCTOS
                                                // ----------------------------------

                                                .requestMatchers(
                                                                "/api/insumos",
                                                                "/api/insumos/**",
                                                                "/api/ingresos",
                                                                "/api/ingresos/**",
                                                                "/api/alertas",
                                                                "/api/alertas/**",
                                                                "/api/proveedores",
                                                                "/api/proveedores/**",
                                                                "/api/proveedor-insumos",
                                                                "/api/proveedor-insumos/**",
                                                                "/api/ventas",
                                                                "/api/ventas/**",
                                                                "/api/productos",
                                                                "/api/productos/**",
                                                                "/api/pedidos",
                                                                "/api/pedidos/**",
                                                                "/api/categorias",
                                                                "/api/categorias/**",
                                                                "/api/recetas",
                                                                "/api/recetas/**")
                                                .hasAnyAuthority(
                                                                "ROLE_ADMIN",
                                                                "ROLE_TRABAJADOR")

                                                // ----------------------------------
                                                // DEMÁS SOLICITUDES
                                                // ----------------------------------

                                                .anyRequest()
                                                .denyAll())

                                // Registrar nuestro filtro JWT
                                .addFilterBefore(
                                                jwtFilter,
                                                UsernamePasswordAuthenticationFilter.class);

                return http.build();
        }

        // ==================================================
        // 2. PROVEEDOR DE AUTENTICACIÓN
        // ==================================================

        @Bean
        public DaoAuthenticationProvider authenticationProvider() {

                // Establecer el servicio encargado de consultar usuarios
                DaoAuthenticationProvider provider = new DaoAuthenticationProvider(
                                detallesUsuarioService);

                // Establecer el mecanismo de verificación de contraseñas
                provider.setPasswordEncoder(passwordEncoder);

                return provider;
        }

        // ==================================================
        // 3. ADMINISTRADOR DE AUTENTICACIÓN
        // ==================================================

        @Bean
        public AuthenticationManager authenticationManager() {

                return new ProviderManager(
                                authenticationProvider());
        }

        // ==================================================
        // 4. CONFIGURACIÓN DE CORS
        // ==================================================

        @Bean
        public CorsConfigurationSource corsConfigurationSource() {

                CorsConfiguration configuration = new CorsConfiguration();

                // Orígenes autorizados para consumir nuestra API
                configuration.setAllowedOrigins(List.of(
                                // el frontend de react se ejecuta en el puerto 5173 y el backend en el puerto
                                // 6031
                                "http://localhost:5173",
                                "http://localhost:6031"));

                // Métodos HTTP permitidos
                configuration.setAllowedMethods(List.of(
                                "GET",
                                "POST",
                                "PUT",
                                "PATCH",
                                "DELETE",
                                "OPTIONS"));

                // Encabezados permitidos en las solicitudes
                configuration.setAllowedHeaders(List.of(
                                "Authorization",
                                "Content-Type",
                                "Accept"));

                // Encabezados disponibles para el frontend
                configuration.setExposedHeaders(List.of(
                                "WWW-Authenticate"));

                // No utilizaremos cookies para la autenticación
                configuration.setAllowCredentials(false);

                // Tiempo de almacenamiento de la respuesta preflight
                configuration.setMaxAge(3600L);

                // Aplicar la configuración a todas las rutas
                UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();

                source.registerCorsConfiguration(
                                "/**",
                                configuration);

                return source;
        }

        // ==================================================
        // 5. EVITAR EL REGISTRO DUPLICADO DEL FILTRO JWT
        // ==================================================

        @Bean
        public FilterRegistrationBean<JwtFilter> jwtFilterRegistration() {

                FilterRegistrationBean<JwtFilter> registration = new FilterRegistrationBean<>(jwtFilter);

                // Evitar que el contenedor Servlet registre
                // automáticamente nuestro filtro
                registration.setEnabled(false);

                return registration;
        }

}
