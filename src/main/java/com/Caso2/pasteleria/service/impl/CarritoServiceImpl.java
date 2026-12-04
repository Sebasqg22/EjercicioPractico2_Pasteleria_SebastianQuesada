package com.Caso2.pasteleria.service.impl;
import com.Caso2.pasteleria.domain.Postre;
import com.Caso2.pasteleria.repository.PostreRepository;
import com.Caso2.pasteleria.repository.ParametroRepository;
import com.Caso2.pasteleria.service.CarritoService;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;
@Service
@SessionScope
public class CarritoServiceImpl implements CarritoService {
    @Autowired
    private PostreRepository postreRepository;
    @Autowired
    private ParametroRepository parametroRepository;
    private final Map<Integer, Integer> carrito = new LinkedHashMap<>();
    @Override
    public void agregarPostre(Integer idPostre, int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("Cantidad incorrecta");
        }
        int cantidadActual = carrito.getOrDefault(idPostre, 0);
        actualizarCantidad(idPostre, cantidadActual + cantidad);
    }
    @Override
    public void actualizarCantidad(Integer idPostre, int cantidad) {
        Postre postre = postreRepository.findById(idPostre)
                .orElseThrow();
        if (!postre.isActivo()) {
            throw new IllegalStateException("Postre no disponible");
        }
        if (cantidad <= 0 || cantidad > postre.getExistencias()) {
            throw new IllegalStateException("Cantidad no disponible");
        }
        carrito.put(idPostre, cantidad);
    }
    @Override
    public void eliminarPostre(Integer idPostre) {
        carrito.remove(idPostre);
    }
    @Override
    public Map<Integer, Integer> obtenerCarrito() {
        return new LinkedHashMap<>(carrito);
    }
    @Override
    public BigDecimal calcularSubtotal() {
        BigDecimal subtotal = BigDecimal.ZERO;
        for (Map.Entry<Integer, Integer> item : carrito.entrySet()) {
            Postre postre = postreRepository.findById(item.getKey())
                    .orElseThrow();
            BigDecimal importe = postre.getPrecio()
                    .multiply(BigDecimal.valueOf(item.getValue()));
            subtotal = subtotal.add(importe);
        }
        return subtotal;
    }
    @Override
    public BigDecimal calcularImpuesto() {
        BigDecimal porcentaje = new BigDecimal(
                parametroRepository.findByClave("IVA_PORCENTAJE")
                        .orElseThrow().getValor());
        return calcularSubtotal().multiply(porcentaje)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
    }
    @Override
    public BigDecimal calcularEnvio() {
        if (carrito.isEmpty()) {
            return BigDecimal.ZERO;
        }
        return new BigDecimal(
                parametroRepository.findByClave("COSTO_ENVIO")
                        .orElseThrow().getValor());
    }
    @Override
    public BigDecimal calcularTotal() {
        return calcularSubtotal()
                .add(calcularImpuesto())
                .add(calcularEnvio());
    }
    @Override
    public void vaciarCarrito() {
        carrito.clear();
    }
}