package com.Caso2.pasteleria.service;
import com.Caso2.pasteleria.domain.Pedido;
import java.util.List;
public interface PedidoService {
    void confirmarPedido(String username);
    List<Pedido> listarPedidosUsuario(String username);
    Pedido buscarPedido(Integer idPedido);

}