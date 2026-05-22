package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name = "aerolinea")
@Getter
@Setter
public class Aerolinea extends Base {
    
    @Column(name = "nombreAerolinea")
    private String nombreAerolinea;

    public Aerolinea(String nombreAerolinea) {
        this.nombreAerolinea = nombreAerolinea;
    }
    
    public Aerolinea() {
    }

}