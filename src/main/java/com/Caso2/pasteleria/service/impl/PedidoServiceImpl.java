package com.Caso2.pasteleria.service.impl;
import com.Caso2.pasteleria.domain.Pedido;
import com.Caso2.pasteleria.repository.PedidoRepository;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import com.Caso2.pasteleria.repository.DetallePedidoRepository;
import com.Caso2.pasteleria.repository.PostreRepository;
import com.Caso2.pasteleria.repository.UsuarioRepository;
import com.Caso2.pasteleria.service.CarritoService;
import com.Caso2.pasteleria.service.PedidoService;
import java.util.List;
import com.Caso2.pasteleria.domain.DetallePedido;
import com.Caso2.pasteleria.domain.Postre;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service
public class PedidoServiceImpl implements PedidoService {
    @Autowired
    private PedidoRepository pedidoRepository;
    @Autowired
    private DetallePedidoRepository detallePedidoRepository;
    @Autowired
    private PostreRepository postreRepository;
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private CarritoService carritoService;
   @Override
@Transactional
public void confirmarPedido(String username) {
    var usuario = usuarioRepository.findByUsername(username)
            .orElseThrow();
    var productos = carritoService.obtenerCarrito();
    if (productos.isEmpty()) {
        throw new IllegalStateException("El carrito se encuentra vacio");
    }
        Pedido pedido = new Pedido();
pedido.setUsuario(usuario);
pedido.setFecha(java.time.LocalDateTime.now());
pedido.setSubtotal(carritoService.calcularSubtotal());
pedido.setImpuesto(carritoService.calcularImpuesto());
pedido.setEnvio(carritoService.calcularEnvio());
pedido.setTotal(carritoService.calcularTotal());
pedido.setEstado(Pedido.Estado.Activo);
pedidoRepository.save(pedido);
for (Map.Entry<Integer, Integer> item : productos.entrySet()) {
    Postre postre = postreRepository.findById(item.getKey())
            .orElseThrow();
    int cantidad = item.getValue();
    if (!postre.isActivo() || cantidad <= 0
            || cantidad > postre.getExistencias()) {
        throw new IllegalStateException("Existencias insuficientes");
    }
    DetallePedido detalle = new DetallePedido();
    detalle.setPedido(pedido);
    detalle.setPostre(postre);
    detalle.setCantidad(cantidad);
    detalle.setPrecioHistorico(postre.getPrecio());
    detallePedidoRepository.save(detalle);
    postre.setExistencias(postre.getExistencias() - cantidad);
    postreRepository.save(postre);
}
TransactionSynchronizationManager.registerSynchronization(
        new TransactionSynchronization() {
    @Override
    public void afterCommit() {
        carritoService.vaciarCarrito();
    }
});
    }
    @Override
@Transactional(readOnly = true)
public List<Pedido> listarPedidosUsuario(String username) {
    var usuario = usuarioRepository.findByUsername(username)
            .orElseThrow();
    return pedidoRepository
            .findByUsuario_IdUsuarioOrderByFechaDesc(usuario.getIdUsuario());
}
    @Override
@Transactional(readOnly = true)
public Pedido buscarPedido(Integer idPedido) {
    return pedidoRepository.findById(idPedido).orElse(null);
}
}

