package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@MappedSuperclass
@Getter
@Setter
@AttributeOverride(name = "id", column = @Column(name = "numeroPago"))
public class Pago extends Base {
    
    @Column(name = "cantidadPago")
    protected int cantidadPago;

    public Pago(int cantidadPago) {
        this.cantidadPago = cantidadPago;
    }

    public Pago() {
    }

}