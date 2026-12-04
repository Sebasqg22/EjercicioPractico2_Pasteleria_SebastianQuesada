package com.Caso2.pasteleria.service.impl;
import com.Caso2.pasteleria.domain.Usuario;
import com.Caso2.pasteleria.domain.Rol;
import com.Caso2.pasteleria.repository.UsuarioRepository;
import com.Caso2.pasteleria.repository.RolRepository;
import com.Caso2.pasteleria.service.UsuarioService;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service
public class UsuarioServiceImpl implements UsuarioService {
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private RolRepository rolRepository;
    private final BCryptPasswordEncoder encoder =
            new BCryptPasswordEncoder();
    @Override
    @Transactional(readOnly = true)
    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }
    @Override
    @Transactional(readOnly = true)
    public Usuario buscarUsuario(Integer idUsuario) {
        return usuarioRepository.findById(idUsuario).orElse(null);
    }
    @Override
    @Transactional(readOnly = true)
    public Usuario buscarPorUsername(String username) {
        return usuarioRepository.findByUsername(username).orElse(null);
    }
    @Override
    @Transactional
    public void guardarUsuario(Usuario usuario) {
        if (usuario.getIdUsuario() == null) {
            usuario.setPassword(encoder.encode(usuario.getPassword()));
        } else {
            Usuario anterior = buscarUsuario(usuario.getIdUsuario());
            if (anterior == null) {
                throw new IllegalStateException("Usuario no encontrado");
            }
            if (usuario.getPassword() == null
                    || usuario.getPassword().isBlank()) {
                usuario.setPassword(anterior.getPassword());
            } else {
                usuario.setPassword(encoder.encode(usuario.getPassword()));
            }
        }
        usuarioRepository.save(usuario);
    }
    @Override
    @Transactional
    public void eliminarUsuario(Integer idUsuario) {
        usuarioRepository.deleteById(idUsuario);
    }
    @Override
    @Transactional
    public void registrarUsuario(Usuario usuario) {
        if (usuarioRepository.existsByUsername(usuario.getUsername())) {
            throw new IllegalStateException("El usuario ya existe");
        }
        if (usuarioRepository.existsByCorreo(usuario.getCorreo())) {
            throw new IllegalStateException("El correo ya esta registrado");
        }
        Rol rol = rolRepository.findByNombre("CLIENTE")
                .orElseThrow();
        usuario.setIdUsuario(null);
        usuario.setPassword(encoder.encode(usuario.getPassword()));
        usuario.setActivo(false);
        usuario.setTokenActivacion(UUID.randomUUID().toString());
        usuario.setRoles(Set.of(rol));
        usuarioRepository.save(usuario);
    }
    @Override
    @Transactional
    public boolean activarUsuario(String token) {
        Usuario usuario = usuarioRepository
                .findByTokenActivacion(token).orElse(null);
        if (usuario == null) {
            return false;
        }
        usuario.setActivo(true);
        usuario.setTokenActivacion(null);
        usuarioRepository.save(usuario);
        return true;
    }
    @Override
    @Transactional
    public void cambiarEstado(Integer idUsuario) {
        Usuario usuario = buscarUsuario(idUsuario);
        if (usuario != null) {
            usuario.setActivo(!usuario.isActivo());
            usuarioRepository.save(usuario);
        }
    }
}
