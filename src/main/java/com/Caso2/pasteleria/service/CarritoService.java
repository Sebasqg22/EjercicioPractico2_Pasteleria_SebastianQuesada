package com.Caso2.pasteleria.service;
import java.math.BigDecimal;
import java.util.Map;
public interface CarritoService {
    void agregarPostre(Integer idPostre, int cantidad);
    void actualizarCantidad(Integer idPostre, int cantidad);
    void eliminarPostre(Integer idPostre);
    Map<Integer, Integer> obtenerCarrito();
    BigDecimal calcularSubtotal();
    BigDecimal calcularImpuesto();
    BigDecimal calcularEnvio();
    BigDecimal calcularTotal();
    void vaciarCarrito();

}