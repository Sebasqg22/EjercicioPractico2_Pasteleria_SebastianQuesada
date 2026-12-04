package com.Caso2.pasteleria.service.impl;
import com.Caso2.pasteleria.domain.Postre;
import com.Caso2.pasteleria.repository.PostreRepository;
import com.Caso2.pasteleria.service.PostreService;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service
public class PostreServiceImpl implements PostreService {
    @Autowired
    private PostreRepository postreRepository;
    @Override
    @Transactional(readOnly = true)
    public List<Postre> listarPostres() {
        return postreRepository.findAll();
    }
    @Override
    @Transactional(readOnly = true)
    public List<Postre> listarPostresActivos() {
        return postreRepository.findByActivoTrue();
    }
    @Override
    @Transactional(readOnly = true)
    public Postre buscarPostre(Integer idPostre) {
        return postreRepository.findById(idPostre).orElse(null);
    }
    @Override
    @Transactional
    public void guardarPostre(Postre postre) {
        postreRepository.save(postre);
    }
    @Override
    @Transactional
    public void eliminarPostre(Integer idPostre) {
        postreRepository.deleteById(idPostre);
    }
    @Override
    @Transactional(readOnly = true)
    public List<Postre> consultarPorCategoria(Integer idCategoria) {
        return postreRepository
                .findByCategoriaPostre_IdCategoriaAndActivoTrueOrderByNombreAsc(idCategoria);
    }
    @Override
    @Transactional(readOnly = true)
    public List<Postre> consultarPorPrecio(BigDecimal minimo, BigDecimal maximo) {
        return postreRepository.consultarPorPrecio(minimo, maximo);
    }
    @Override
    @Transactional(readOnly = true)
    public List<Object[]> reporteVentas() {
        return postreRepository.reporteVentas();
    }
}