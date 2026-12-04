package com.Caso2.pasteleria.controller;
import com.Caso2.pasteleria.domain.Usuario;
import com.Caso2.pasteleria.service.UsuarioService;
import com.Caso2.pasteleria.repository.RolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller
@RequestMapping("/usuarios")
public class UsuarioController {
    @Autowired
    private UsuarioService usuarioService;
    @Autowired
    private RolRepository rolRepository;
    @GetMapping("/listado")
    public String listado(Model model) {
        model.addAttribute("usuarios",
                usuarioService.listarUsuarios());
        model.addAttribute("roles",
                rolRepository.findAll());
        model.addAttribute("usuario", new Usuario());
        return "usuarios/listado";
    }
@PostMapping("/guardar")
public String guardar(Usuario usuario,
        RedirectAttributes redirectAttributes) {
    try {
        usuarioService.guardarUsuario(usuario);
        redirectAttributes.addFlashAttribute("mensaje",
                "Usuario guardado correctamente");
    } catch (Exception e) {
        redirectAttributes.addFlashAttribute("error",
                "No se guardo el usuario");
    }
    return "redirect:/usuarios/listado";
}
@PostMapping("/eliminar/{idUsuario}")
public String eliminar(@PathVariable Integer idUsuario,
        RedirectAttributes redirectAttributes) {
    try {
        usuarioService.eliminarUsuario(idUsuario);
        redirectAttributes.addFlashAttribute("mensaje",
                "Usuario eliminado");
    } catch (Exception e) {
        redirectAttributes.addFlashAttribute("error",
                "No se puede eliminar el usuario");
    }
    return "redirect:/usuarios/listado";
}
@GetMapping("/modificar/{idUsuario}")
public String modificar(@PathVariable Integer idUsuario,
        Model model) {
    model.addAttribute("usuario",
            usuarioService.buscarUsuario(idUsuario));
    model.addAttribute("roles", rolRepository.findAll());
    return "usuarios/modificar";
}
}