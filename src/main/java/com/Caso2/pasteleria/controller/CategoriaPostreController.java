package com.Caso2.pasteleria.controller;
import com.Caso2.pasteleria.domain.CategoriaPostre;
import com.Caso2.pasteleria.service.CategoriaPostreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller
@RequestMapping("/categorias")
public class CategoriaPostreController {
    @Autowired
    private CategoriaPostreService categoriaPostreService;
    @GetMapping("/listado")
    public String listado(Model model) {
        model.addAttribute("categorias",
                categoriaPostreService.listarCategorias());
        model.addAttribute("categoria", new CategoriaPostre());
        return "categorias/listado";
    }
@PostMapping("/guardar")
public String guardar(CategoriaPostre categoria,
        RedirectAttributes redirectAttributes) {
    categoriaPostreService.guardarCategoria(categoria);
    redirectAttributes.addFlashAttribute("mensaje",
            "La categoria se guardo correctamente");
    return "redirect:/categorias/listado";
}
@PostMapping("/eliminar/{idCategoria}")
public String eliminar(@PathVariable Integer idCategoria,
        RedirectAttributes redirectAttributes) {
    try {
        categoriaPostreService.eliminarCategoria(idCategoria);
        redirectAttributes.addFlashAttribute("mensaje",
                "La Categoria fue eliminada");
    } catch (Exception e) {
        redirectAttributes.addFlashAttribute("error",
                "No se pudo eliminar la categoria");
    }
    return "redirect:/categorias/listado";
}
@GetMapping("/modificar/{idCategoria}")
public String modificar(@PathVariable Integer idCategoria,
        Model model) {
    model.addAttribute("categoria",
            categoriaPostreService.buscarCategoria(idCategoria));
    return "categorias/modificar";
}

}