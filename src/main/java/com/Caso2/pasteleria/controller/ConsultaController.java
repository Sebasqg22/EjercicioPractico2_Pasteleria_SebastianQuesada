package com.Caso2.pasteleria.controller;
import com.Caso2.pasteleria.service.PostreService;
import com.Caso2.pasteleria.service.CategoriaPostreService;
import java.math.BigDecimal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller
@RequestMapping("/consultas")
public class ConsultaController {
    @Autowired
    private PostreService postreService;
    @Autowired
    private CategoriaPostreService categoriaPostreService;
    @GetMapping("/postres")
    public String consultarPostres(
            @RequestParam(required = false) Integer idCategoria,
            @RequestParam(required = false) BigDecimal minimo,
            @RequestParam(required = false) BigDecimal maximo,
            Model model) {
        model.addAttribute("categorias",
                categoriaPostreService.listarCategorias());
        if (idCategoria != null) {
            model.addAttribute("postres",
                    postreService.consultarPorCategoria(idCategoria));
        } else if (minimo != null && maximo != null) {
            model.addAttribute("postres",
                    postreService.consultarPorPrecio(minimo, maximo));
        } else {
            model.addAttribute("postres",
                    postreService.listarPostresActivos());
        }
        return "consultas/postres";
    }
    @GetMapping("/reporte")
    public String reporte(Model model) {
        model.addAttribute("ventas",
                postreService.reporteVentas());
        return "consultas/reporte";
    }
}