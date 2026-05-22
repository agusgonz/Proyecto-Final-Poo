package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;


@Entity
@Table(name = "fecha")
@Getter
@Setter
@AttributeOverride(name = "id", column = @Column(name = "idFecha"))
public class Fecha extends Base {
    
    @Column(name = "fecha")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha;

    public Fecha() {
    }
    
    public Fecha(Date fecha) {
        this.fecha = fecha;
    }

}