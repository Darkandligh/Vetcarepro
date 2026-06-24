package com.darkand.vetcareprobackend.model;


import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "razas")

public class Raza {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_especie", nullable = false)
    private Especie especie;

    @Column(nullable = false, length = 50)
    private String nombre;

    //Constructor vacio
    public Raza() {}

    //Getters
    public Long getId(){return  this.id;}
    public Long getIdEspecie(){return this.especie.getId();}
    public String getNombre(){return this.nombre;}
    public Especie getEspecie(){return  this.especie;}


    //Setters
    public void setId(Long id){this.id = id;}
    public void setEspecie(Especie especie){this.especie = especie;}
    public void setNombre(String nombre){this.nombre = nombre;}


}
