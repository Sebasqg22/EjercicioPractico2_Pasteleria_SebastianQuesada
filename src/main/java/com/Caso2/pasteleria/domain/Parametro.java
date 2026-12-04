package com.Caso2.pasteleria.domain;
import jakarta.persistence.*;
@Entity
@Table(name = "parametro")
public class Parametro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_parametro")
    private Integer idParametro;
    private String clave;
    private String valor;
    private String descripcion;
public String getValor() {
    return valor;
}
public void setValor(String valor) {
    this.valor = valor;
}
}
