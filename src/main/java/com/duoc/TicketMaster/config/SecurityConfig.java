package com.duoc.TicketMaster.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Configuración de seguridad HTTP para el microservicio TicketMaster.
 *
 * <p>Configura el servicio como un servidor de recursos OAuth 2.0 (Resource Server)
 * que valida tokens JWT emitidos por el proveedor de identidad configurado
 * mediante {@code spring.security.oauth2.resourceserver.jwt.issuer-uri}.</p>
 */
@Configuration
public class SecurityConfig {

    /**
     * Define la cadena de filtros de seguridad HTTP de la aplicación.
     *
     * <p>Deshabilita CSRF para APIs stateless, exige autenticación mediante JWT
     * en los endpoints bajo {@code /api/resumenes/**} y habilita la validación
     * de tokens JWT en el servidor de recursos.</p>
     *
     * @param http constructor de seguridad HTTP provisto por Spring Security
     * @return la cadena de filtros de seguridad configurada ({@link SecurityFilterChain})
     * @throws Exception si ocurre un error al construir la configuración de seguridad
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/resumenes/**").authenticated()
                        .anyRequest().permitAll()
                )
                .oauth2ResourceServer(oauth2 -> oauth2.jwt(Customizer.withDefaults()));

        return http.build();
    }
}