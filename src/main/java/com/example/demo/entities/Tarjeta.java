package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "tarjeta")
@Getter
@Setter
public class Tarjeta extends Pago {
    
    @Column(name = "numeroTarjeta")
    private int numeroTarjeta;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipoTarjeta")
    private TipoTarjeta tipoTarjeta;

    public Tarjeta() {
    }

    public Tarjeta(int numeroTarjeta, TipoTarjeta tipoTarjeta) {
        this.numeroTarjeta = numeroTarjeta;
        this.tipoTarjeta = tipoTarjeta;
    }

    public Tarjeta(int numeroTarjeta, TipoTarjeta tipoTarjeta, int cantidadPago) {
        super(cantidadPago);
        this.numeroTarjeta = numeroTarjeta;
        this.tipoTarjeta = tipoTarjeta;
    }

}