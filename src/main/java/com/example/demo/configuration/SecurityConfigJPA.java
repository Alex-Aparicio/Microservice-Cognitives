package com.example.demo.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.example.demo.service.CustomUserDetailsService;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class SecurityConfigJPA {

        private final CustomUserDetailsService userDetailsService;

        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
                // contraseña Alex :123456
                http            
                                
                                .authorizeHttpRequests(auth -> auth
                                                        .requestMatchers("/signin", "/signup","/api/users/**","/api/roles/**","/v3/api-docs/**").permitAll()
                                                
                                                .requestMatchers("/api/users/**","/api/roles/**").hasRole("ADMIN")
                                                
                                                .requestMatchers( 
                                                                "/swagger-ui/**", "/swagger-ui.html",
                                                                "/api/textAnalysis/**",
                                                                "/api/imageAnalysis/**")
                                                .hasAnyRole("USER", "ADMIN")
                                                
                                                .anyRequest().authenticated())
                                                .userDetailsService(userDetailsService)
                                // <<=== ESTA LÍNEA ES LA CORRECTA
                                .httpBasic(basic -> {
                                })
                                .csrf(csrf -> csrf.disable());

                return http.build();
        }

        @Bean
        public PasswordEncoder passwordEncoder() {
                return new BCryptPasswordEncoder();
        }

        @Bean
        public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
                return config.getAuthenticationManager();
        }
}
