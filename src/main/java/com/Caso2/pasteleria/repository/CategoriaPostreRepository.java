package com.Caso2.pasteleria.repository;
import com.Caso2.pasteleria.domain.CategoriaPostre;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CategoriaPostreRepository 
        extends JpaRepository<CategoriaPostre, Integer> {

}