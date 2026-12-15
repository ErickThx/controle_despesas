package com.erick.controle_despesas.Configs;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

// classe de configuração do Spring Security
@Configuration
public class SecurityConfig {

    // BCrypt embaralha a senha no banco fica um código, e nunca a senha de verdade
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // define o login HTTP Basic e quais rotas são públicas e quais exigem login
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .httpBasic(Customizer.withDefaults())
                .authorizeHttpRequests(auth -> auth
                        // POST /usuarios e o Swagger são públicos senão ninguém iria conseguir se cadastrar
                        .requestMatchers(HttpMethod.POST, "/usuarios").permitAll()
                        .requestMatchers("/swagger-ui/**", "/swagger-ui.html", "/v3/api-docs/**").permitAll()
                        // só o perfil ADMIN pode excluir o COMUM recebe 403
                        .requestMatchers(HttpMethod.DELETE, "/**").hasRole("ADMIN")
                        // o resto exige login
                        .anyRequest().authenticated()
                );

        return http.build();
    }
}
