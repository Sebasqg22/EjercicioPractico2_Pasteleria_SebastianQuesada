package com.Caso2.pasteleria.repository;
import com.Caso2.pasteleria.domain.Usuario;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    Optional<Usuario> findByUsername(String username);
    Optional<Usuario> findByTokenActivacion(String tokenActivacion);
    boolean existsByUsername(String username);
    boolean existsByCorreo(String correo);

}