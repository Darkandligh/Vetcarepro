package com.darkand.vetcareprobackend.model;


import jakarta.persistence.*;

@Entity
@Table(name = "especies")



public class Especie {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String nombre;

    //Constructor vacio requerido por spring
    public   Especie(){ }

    //Getters:
    public Long getId(){
        return this.id;
    }
    public String getNombre(){
        return this.nombre;
    }
    //Setters
    public void setId(Long id){
        this.id = id;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
}


