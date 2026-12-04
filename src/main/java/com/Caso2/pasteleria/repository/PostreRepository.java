package com.Caso2.pasteleria.repository;
import com.Caso2.pasteleria.domain.Postre;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
public interface PostreRepository extends JpaRepository<Postre, Integer> {
    List<Postre> findByActivoTrue();
    List<Postre> findByCategoriaPostre_IdCategoriaAndActivoTrueOrderByNombreAsc(
            Integer idCategoria);

    @Query("SELECT p FROM Postre p WHERE p.existencias > 0 "
            + "AND p.precio BETWEEN :minimo AND :maximo")
    List<Postre> consultarPorPrecio(
            @Param("minimo") BigDecimal minimo,
            @Param("maximo") BigDecimal maximo);

    @Query(value = "SELECT p.nombre, SUM(d.cantidad) AS unidades, "
            + "SUM(d.cantidad * d.precio_historico) AS total "
            + "FROM postre p "
            + "INNER JOIN detalle_pedido d ON p.id_postre = d.id_postre "
            + "GROUP BY p.id_postre, p.nombre",
            nativeQuery = true)
    List<Object[]> reporteVentas();

}