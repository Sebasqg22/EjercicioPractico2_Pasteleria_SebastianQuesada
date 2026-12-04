package com.Caso2.pasteleria.repository;
import com.Caso2.pasteleria.domain.Pedido;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PedidoRepository extends JpaRepository<Pedido, Integer>{
    List<Pedido> findByUsuario_IdUsuarioOrderByFechaDesc(Integer idUsuario);
}
