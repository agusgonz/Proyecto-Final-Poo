package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;


@Entity
@Table(name = "aeropuerto")
@Getter
@Setter
public class Aeropuerto extends Base {
    
    @Column(name = "nombreAeropuerto")
    private String nombreAeropuerto;
    
    @ManyToOne
    @JoinColumn(name = "ciudad")
    private Ciudad ciudad;
    
    public Aeropuerto(String nombreAeropuerto, Ciudad ciudad) {
        this.nombreAeropuerto = nombreAeropuerto;
        this.ciudad = ciudad;
    }

    public Aeropuerto() {
    }
    

}