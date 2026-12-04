package com.Caso2.pasteleria.domain;
import jakarta.persistence.*;
import java.util.List;
@Entity
@Table(name = "categoria_postre")
public class CategoriaPostre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_categoria")
    private Integer idCategoria;
    private String nombre;
    private String descripcion;
    private boolean activo = true;
    @OneToMany(mappedBy = "categoriaPostre")
    private List<Postre> postres;
    public Integer getIdCategoria() {
        return idCategoria;
    }
    public void setIdCategoria(Integer idCategoria) {
        this.idCategoria = idCategoria;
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
    public boolean isActivo() {
        return activo;
    }
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    public List<Postre> getPostres() {
        return postres;
    }
    public void setPostres(List<Postre> postres) {
        this.postres = postres;
    }
}

