package com.Caso2.pasteleria.domain;
import jakarta.persistence.*;
@Entity
@Table(name = "ruta")
public class Ruta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ruta")
    private Integer idRuta;
    private String ruta;
    @Column(name = "requiere_rol")
    private boolean requiereRol;
    @ManyToOne
    @JoinColumn(name = "id_rol")
    private Rol rol;
public String getRuta() {
    return ruta;
}

public void setRuta(String ruta) {
    this.ruta = ruta;
}

public Rol getRol() {
    return rol;
}

public void setRol(Rol rol) {
    this.rol = rol;
}
}