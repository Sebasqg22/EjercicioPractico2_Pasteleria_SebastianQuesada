package com.Caso2.pasteleria.controller;
import com.Caso2.pasteleria.domain.Postre;
import com.Caso2.pasteleria.service.PostreService;
import com.Caso2.pasteleria.service.CategoriaPostreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller
@RequestMapping("/postres")
public class PostreController {
    @Autowired
    private PostreService postreService;
    @Autowired
    private CategoriaPostreService categoriaPostreService;
    @GetMapping("/listado")
    public String listado(Model model) {
        model.addAttribute("postres",
                postreService.listarPostres());
        model.addAttribute("categorias",
                categoriaPostreService.listarCategorias());
        model.addAttribute("postre", new Postre());
        return "postres/listado";
    }
    @GetMapping("/catalogo")
    public String catalogo(Model model) {

        model.addAttribute("postres",
                postreService.listarPostresActivos());
        return "postres/catalogo";
    }
@PostMapping("/guardar")
public String guardar(Postre postre,
        RedirectAttributes redirectAttributes) {

    postreService.guardarPostre(postre);

    redirectAttributes.addFlashAttribute("mensaje",
            "Postre guardado correctamente");

    return "redirect:/postres/listado";
}
@PostMapping("/eliminar/{idPostre}")
public String eliminar(@PathVariable Integer idPostre,
        RedirectAttributes redirectAttributes) {

    try {
        postreService.eliminarPostre(idPostre);

        redirectAttributes.addFlashAttribute("mensaje",
                "Postre eliminado correctamente");

    } catch (Exception e) {
        redirectAttributes.addFlashAttribute("error",
                "No se puede eliminar el postre");
    }

    return "redirect:/postres/listado";
}
@GetMapping("/modificar/{idPostre}")
public String modificar(@PathVariable Integer idPostre,
        Model model) {

    model.addAttribute("postre",
            postreService.buscarPostre(idPostre));

    model.addAttribute("categorias",
            categoriaPostreService.listarCategorias());

    return "postres/modificar";
}
}
