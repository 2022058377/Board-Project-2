package com.example.registrationweb.config;

import com.example.registrationweb.model.user.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.CsrfConfigurer;
import org.springframework.security.config.annotation.web.configurers.HttpBasicConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
public class WebConfig {

    @Autowired private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Autowired private JwtExceptionFilter jwtExceptionFilter;

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration corsConfiguration = new CorsConfiguration();
        corsConfiguration.setAllowedOrigins(List.of("http://localhost:3000", "http://1127.0.0.1:3000"));
        corsConfiguration.setAllowedMethods(List.of("GET", "POST", "PATCH", "DELETE"));
        corsConfiguration.setAllowedHeaders(List.of("*"));

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/api/v1/**", corsConfiguration);

        return source;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http.cors(Customizer.withDefaults())
                .authorizeHttpRequests(
                        (request) -> request
                                .requestMatchers(HttpMethod.POST, "/api/*/users", "/api/*/users/authenticate")
                                .permitAll()
                                .requestMatchers(HttpMethod.GET,
                                        "/api/*/session-speakers",
                                        "/api/*/users/session-speakers/**",
                                        "/api/*/crash-sessions",
                                        "/api/v1/crash-sessions/**")
                                .permitAll()
                                .requestMatchers("/api/*/session-speakers",
                                        "/api/*/users/session-speakers/**",
                                        "/api/*/crash-sessions",
                                        "/api/v1/crash-sessions/**")
                                .hasAuthority(Role.ADMIN.name())
                                .anyRequest().authenticated()
                )
                .sessionManagement((session) -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .csrf(CsrfConfigurer::disable)
                .httpBasic(HttpBasicConfigurer::disable)
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                .addFilterBefore(jwtExceptionFilter, JwtAuthenticationFilter.class);

        return  http.build();
    }
}
