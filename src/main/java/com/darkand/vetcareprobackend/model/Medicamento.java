package com.darkand.vetcareprobackend.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;

@Entity
@Table(name = "medicamentos")
public class Medicamento {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank( message = "No puede estar vacia")
    @Column(length = 50, unique = true, nullable = false)
    private String codigo;

    @NotBlank( message = "No puede estar vacia")
    @Column(length = 50, nullable = false)
    private String nombre;


    @Column(length = 50, nullable = false)
    private int cantidad;


    @Column(length =  50, nullable = false)
    private BigDecimal precio;


    public Medicamento(){}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int  cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }
}
