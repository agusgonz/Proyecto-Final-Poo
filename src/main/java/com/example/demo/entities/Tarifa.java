package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "tarifa")
@Getter
@Setter
@AttributeOverride(name = "id", column = @Column(name = "numeroTarifa"))
public class Tarifa extends Base {
    
    @Column(name = "impuestoTarifa")
    private int impuestoTarifa;

    @Column(name = "precioTarifa")
    private int precioTarifa;

    @Enumerated(EnumType.STRING)
    @Column(name = "claseTarifa")
    private Clase claseTarifa;

    @ManyToOne
    @JoinColumn(name = "vuelo")
    private Vuelo vuelo;

    public Tarifa(int impuestoTarifa, int precioTarifa, Clase claseTarifa,  Vuelo vuelo) {
        this.impuestoTarifa = impuestoTarifa;
        this.precioTarifa = precioTarifa;
        this.claseTarifa = claseTarifa;
        this.vuelo = vuelo;
    }

    public Tarifa() {
    }

}