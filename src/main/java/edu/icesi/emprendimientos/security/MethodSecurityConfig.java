package edu.icesi.emprendimientos.security;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

/**
 * Habilita @PreAuthorize solo en el perfil por defecto (H2).
 * En el perfil "sid" (Supabase + MongoDB), los controllers MongoDB
 * no usan @PreAuthorize — la seguridad se gestiona via URL rules
 * en el API security chain (anyRequest().authenticated()).
 */
@Configuration
@Profile("!sid")
@EnableMethodSecurity
public class MethodSecurityConfig {
}
