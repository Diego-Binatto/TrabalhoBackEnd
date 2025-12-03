package com.example.sghss.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;
    private final CustomUserDetailsService userDetailsService;

    public SecurityConfig(JwtAuthFilter jwtAuthFilter, CustomUserDetailsService userDetailsService) {
        this.jwtAuthFilter = jwtAuthFilter;
        this.userDetailsService = userDetailsService;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/login").permitAll()
                        .requestMatchers("/v3/api-docs/**", "/swagger-ui/**").permitAll()
                        .requestMatchers("/api/admin/**").hasRole("ADMIN")
                        .requestMatchers("/api/telemedicina/**").hasAnyRole("MEDICO", "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/prontuarios/paciente/**").hasAnyRole("MEDICO", "ADMIN", "PACIENTE")
                        .requestMatchers("/api/prontuarios/**").hasAnyRole("MEDICO", "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/receitas/validar/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/receitas/paciente/**").hasAnyRole("MEDICO", "ADMIN", "PACIENTE")
                        .requestMatchers("/api/receitas/**").hasAnyRole("MEDICO", "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/consultas/paciente/**").hasAnyRole("MEDICO", "ADMIN", "RECEPCIONISTA", "PACIENTE")
                        .requestMatchers(HttpMethod.POST, "/api/consultas").hasAnyRole("MEDICO", "ADMIN", "RECEPCIONISTA", "PACIENTE")
                        .requestMatchers(HttpMethod.PUT, "/api/consultas/*/cancelar").hasAnyRole("MEDICO", "ADMIN", "RECEPCIONISTA", "PACIENTE")
                        .requestMatchers("/api/consultas/**").hasAnyRole("MEDICO", "ADMIN", "RECEPCIONISTA")
                        .requestMatchers(HttpMethod.GET, "/api/exames/paciente/**").hasAnyRole("MEDICO", "ADMIN", "RECEPCIONISTA", "PACIENTE")
                        .requestMatchers(HttpMethod.POST, "/api/exames").hasAnyRole("MEDICO", "ADMIN", "RECEPCIONISTA", "PACIENTE")
                        .requestMatchers(HttpMethod.PUT, "/api/exames/*/cancelar").hasAnyRole("MEDICO", "ADMIN", "PACIENTE")
                        .requestMatchers("/api/exames/**").hasAnyRole("MEDICO", "ADMIN", "RECEPCIONISTA")
                        .requestMatchers("/api/profissionais/**").hasRole("ADMIN")
                        .requestMatchers("/api/agendas/**").hasAnyRole("MEDICO", "ADMIN")
                        .requestMatchers("/api/leitos/**").hasAnyRole("MEDICO", "ADMIN")
                        .requestMatchers("/api/internacoes/**").hasAnyRole("MEDICO", "ADMIN")
                        .requestMatchers("/api/notificacoes/**").hasAnyRole("ADMIN", "MEDICO", "RECEPCIONISTA")
                        .requestMatchers("/api/relatorios/**").hasRole("ADMIN")
                        .requestMatchers("/api/pacientes/**").hasAnyRole("ADMIN", "MEDICO", "RECEPCIONISTA")
                        .anyRequest().authenticated()
                )
                .authenticationProvider(daoAuthenticationProvider())
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        // Permite {bcrypt} e {noop} para facilitar seeds de desenvolvimento; padrao continua sendo bcrypt.
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider daoAuthenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }
}
