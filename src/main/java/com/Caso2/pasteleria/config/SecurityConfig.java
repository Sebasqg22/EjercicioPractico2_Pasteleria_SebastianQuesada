package com.Caso2.pasteleria.config;
import com.Caso2.pasteleria.repository.RutaRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http, RutaRepository rutaRepository) throws Exception {
        http.authorizeHttpRequests(auth -> {
            rutaRepository.findByRequiereRolFalse()
                    .forEach(ruta -> auth
                    .requestMatchers(ruta.getRuta())
                    .permitAll());
            rutaRepository.findByRequiereRolTrue()
                    .forEach(ruta -> auth
                    .requestMatchers(ruta.getRuta())
                    .hasRole(ruta.getRol().getNombre()));
            auth.anyRequest().denyAll();
        });
        http.formLogin(login -> login
        .loginPage("/login")
        .loginProcessingUrl("/login")
        .usernameParameter("username")
        .passwordParameter("password")
        .defaultSuccessUrl("/", true)
        .failureUrl("/login?error")
        .permitAll());
        http.logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout")
                .permitAll());
        http.exceptionHandling(error -> error
                .accessDeniedPage("/acceso_denegado"));
        return http.build();
    }
}