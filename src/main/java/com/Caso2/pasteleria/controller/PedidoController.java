package com.Caso2.pasteleria.controller;
import com.Caso2.pasteleria.service.PedidoService;
import java.security.Principal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller
@RequestMapping("/pedidos")
public class PedidoController {
    @Autowired
    private PedidoService pedidoService;
    @GetMapping("/mis-pedidos")
    public String misPedidos(Principal principal, Model model) {

        model.addAttribute("pedidos",
                pedidoService.listarPedidosUsuario(principal.getName()));
        return "pedidos/mis-pedidos";
    }
}