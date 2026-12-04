package com.Caso2.pasteleria.domain;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity
@Table(name = "postre")
public class Postre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_postre")
    private Integer idPostre;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private Integer existencias;
    private boolean activo = true;
    @ManyToOne
    @JoinColumn(name = "id_categoria")
    private CategoriaPostre categoriaPostre;
    public Integer getIdPostre() {
        return idPostre;
    }
    public void setIdPostre(Integer idPostre) {
        this.idPostre = idPostre;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public BigDecimal getPrecio() {
        return precio;
    }
    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }
    public Integer getExistencias() {
        return existencias;
    }

    public void setExistencias(Integer existencias) {
        this.existencias = existencias;
    }
    public boolean isActivo() {
        return activo;
    }
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    public CategoriaPostre getCategoriaPostre() {
        return categoriaPostre;
    }
    public void setCategoriaPostre(CategoriaPostre categoriaPostre) {
        this.categoriaPostre = categoriaPostre;
    }
}