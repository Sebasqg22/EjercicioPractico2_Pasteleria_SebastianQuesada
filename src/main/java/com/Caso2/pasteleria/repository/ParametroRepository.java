package com.Caso2.pasteleria.repository;
import com.Caso2.pasteleria.domain.Parametro;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ParametroRepository extends JpaRepository<Parametro, Integer>{
    Optional<Parametro> findByClave(String clave);
    
}
