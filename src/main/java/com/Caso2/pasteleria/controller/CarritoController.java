package com.Caso2.pasteleria.controller;
import com.Caso2.pasteleria.service.CarritoService;
import com.Caso2.pasteleria.service.PostreService;
import com.Caso2.pasteleria.service.PedidoService;
import java.security.Principal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller
@RequestMapping("/carrito")
public class CarritoController {
    @Autowired
    private CarritoService carritoService;
    @Autowired
    private PostreService postreService;
    @Autowired
    private PedidoService pedidoService;
    @GetMapping("/listado")
    public String listado(Model model) {
        model.addAttribute("carrito",
                carritoService.obtenerCarrito());
        model.addAttribute("postres",
                postreService.listarPostres());
        model.addAttribute("subtotal",
                carritoService.calcularSubtotal());
        model.addAttribute("impuesto",
                carritoService.calcularImpuesto());
        model.addAttribute("envio",
                carritoService.calcularEnvio());
        model.addAttribute("total",
                carritoService.calcularTotal());
        return "carrito/listado";
    }
    @PostMapping("/agregar")
public String agregar(@RequestParam Integer idPostre,
        @RequestParam(defaultValue = "1") int cantidad,
        RedirectAttributes redirectAttributes) {
    try {
        carritoService.agregarPostre(idPostre, cantidad);
        redirectAttributes.addFlashAttribute("mensaje",
                "Se agrego el postre al carrito");
    } catch (Exception e) {
        redirectAttributes.addFlashAttribute("error",
                e.getMessage());
    }
    return "redirect:/postres/catalogo";
}
@PostMapping("/eliminar/{idPostre}")
public String eliminar(@PathVariable Integer idPostre) {
    carritoService.eliminarPostre(idPostre);
    return "redirect:/carrito/listado";
}
@PostMapping("/actualizar")
public String actualizar(@RequestParam Integer idPostre,
        @RequestParam int cantidad,
        RedirectAttributes redirectAttributes) {
    try {
        carritoService.actualizarCantidad(idPostre, cantidad);
        redirectAttributes.addFlashAttribute("mensaje",
                "Se actualizo la cantidad");

    } catch (Exception e) {
        redirectAttributes.addFlashAttribute("error",
                e.getMessage());
    }
    return "redirect:/carrito/listado";
}
@PostMapping("/confirmar")
public String confirmar(Principal principal,
        RedirectAttributes redirectAttributes) {
    try {
        pedidoService.confirmarPedido(principal.getName());
        redirectAttributes.addFlashAttribute("mensaje",
                "Se realizo el pedido correctamente");
        return "redirect:/pedidos/mis-pedidos";
    } catch (Exception e) {
        redirectAttributes.addFlashAttribute("error",
                "No se confirmo el pedido");
        return "redirect:/carrito/listado";
    }
}
}