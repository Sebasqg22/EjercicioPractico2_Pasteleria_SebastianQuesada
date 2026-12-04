package com.Caso2.pasteleria.controller;
import com.Caso2.pasteleria.domain.Usuario;
import com.Caso2.pasteleria.service.UsuarioService;
import com.Caso2.pasteleria.service.CorreoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller
@RequestMapping("/registro")
public class RegistroController {
    @Autowired
    private UsuarioService usuarioService;
    @Autowired
    private CorreoService correoService;
    @GetMapping
    public String registro(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "registro/formulario";
    }
    @GetMapping("/activar")
    public String activar(@RequestParam String token,
            RedirectAttributes redirectAttributes) {
        if (usuarioService.activarUsuario(token)) {
            redirectAttributes.addFlashAttribute("mensaje",
                    "Se activo la cuenta correctamente");
        } else {
            redirectAttributes.addFlashAttribute("error",
                    "Token de activacion invalido");
        }
        return "redirect:/login";
    }
    @PostMapping("/guardar")
public String registrar(Usuario usuario,
        RedirectAttributes redirectAttributes) {
    try {
        usuarioService.registrarUsuario(usuario);
        correoService.enviarActivacion(
                usuario.getCorreo(),
                usuario.getNombre(),
                usuario.getTokenActivacion());
        redirectAttributes.addFlashAttribute("mensaje",
                "Mira la bandeja del correo para activar su cuenta");
        return "redirect:/login";
    } catch (Exception e) {
        e.printStackTrace();
        redirectAttributes.addFlashAttribute("error",
                "No se completo el registro");
        return "redirect:/registro";
    }
}
}