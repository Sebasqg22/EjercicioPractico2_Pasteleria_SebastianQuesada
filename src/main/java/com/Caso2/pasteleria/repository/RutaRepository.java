package com.Caso2.pasteleria.repository;
import com.Caso2.pasteleria.domain.Ruta;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RutaRepository extends JpaRepository<Ruta, Integer> {
    List<Ruta> findByRequiereRolFalse();
    List<Ruta> findByRequiereRolTrue();

}