package com.Caso2.pasteleria.service.impl;
import com.Caso2.pasteleria.domain.CategoriaPostre;
import com.Caso2.pasteleria.repository.CategoriaPostreRepository;
import com.Caso2.pasteleria.service.CategoriaPostreService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CategoriaPostreServiceImpl implements CategoriaPostreService {

    @Autowired
    private CategoriaPostreRepository categoriaPostreRepository;

    @Override
    @Transactional(readOnly = true)
    public List<CategoriaPostre> listarCategorias() {
        return categoriaPostreRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public CategoriaPostre buscarCategoria(Integer idCategoria) {
        return categoriaPostreRepository.findById(idCategoria).orElse(null);
    }

    @Override
    @Transactional
    public void guardarCategoria(CategoriaPostre categoria) {
        categoriaPostreRepository.save(categoria);
    }

    @Override
    @Transactional
    public void eliminarCategoria(Integer idCategoria) {
        CategoriaPostre categoria = buscarCategoria(idCategoria);

        if (categoria != null) {
            if (!categoria.getPostres().isEmpty()) {
                throw new IllegalStateException(
                        "La categoria tiene postres asociados");
            }

            categoriaPostreRepository.delete(categoria);
        }
    }
}