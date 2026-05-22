package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "reserva")
@Getter
@Setter
@AttributeOverride(name = "id", column = @Column(name = "numeroReserva"))
public class Reserva extends Base {
    
    @ManyToOne
    @JoinColumn(name = "vueloReservado")
    private Vuelo vueloReservado;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "pago")
    private Tarjeta pago;
    
    public Reserva() {
    }

    public Reserva(Vuelo vueloReservado, Tarjeta pago) {
        this.vueloReservado = vueloReservado;
        this.pago = pago;
    }

}