package com.kutuphane.yonetim.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                // 1. HERKESE AÇIK OLANLAR (HTML, CSS, JS ve SWAGGER!)
                .requestMatchers(
                    "/", "/index.html", "/kayit.html", "/kitaplar.html", "/admin.html", 
                    "/css/**", "/js/**", 
                    "/api/kullanici/giris", "/api/kullanici/kayit",
                    "/error",
                    
                    // !!! İŞTE YENİ EKLENEN SWAGGER ADRESLERİ !!!
                    "/v3/api-docs/**",
                    "/swagger-ui/**",
                    "/swagger-ui.html"
                ).permitAll()
                
                // 2. DİĞERLERİ KİLİTLİ
                .requestMatchers("/api/kitap/**").authenticated()
                .requestMatchers("/api/puan/**").authenticated()
                .requestMatchers("/api/odunc/**").authenticated()
                .requestMatchers("/api/istatistik/**").authenticated()
                .requestMatchers("/api/kullanici/**").authenticated()
                .anyRequest().authenticated()
            )
            .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}