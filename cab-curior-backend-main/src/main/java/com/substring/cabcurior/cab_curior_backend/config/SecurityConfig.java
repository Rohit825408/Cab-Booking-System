package com.substring.cabcurior.cab_curior_backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth
                        // 🔓 PUBLIC APIs
                        .requestMatchers(
                                "/api/v2/auth/**",
                                "/api/v2/auth/register",
                                "/debug/**",
                                "/api/v2/auth/forgot-password-otp",
                                "/api/v2/auth/reset-password-otp").permitAll()


                        // 🔐 EVERYTHING ELSE NEEDS BASIC AUTH
                        .anyRequest().authenticated()
                )

                // ✅ BASIC AUTH
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}