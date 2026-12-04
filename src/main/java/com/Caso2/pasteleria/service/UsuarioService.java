package com.Caso2.pasteleria.service;
import com.Caso2.pasteleria.domain.Usuario;
import java.util.List;
public interface UsuarioService {
    List<Usuario> listarUsuarios();
    Usuario buscarUsuario(Integer idUsuario);
    Usuario buscarPorUsername(String username);
    void guardarUsuario(Usuario usuario);
    void eliminarUsuario(Integer idUsuario);
    void registrarUsuario(Usuario usuario);
    boolean activarUsuario(String token);
    void cambiarEstado(Integer idUsuario);

}