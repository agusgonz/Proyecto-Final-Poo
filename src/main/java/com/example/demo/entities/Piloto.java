package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.envers.Audited;

@Entity
@Table(name = "piloto")
@Getter
@Setter
@AttributeOverride(name = "id", column = @Column(name = "numeroPiloto"))
public class Piloto extends Persona {

    public Piloto(int dniPersona, String nombrePersona, String apellidoPersona) {
        super(dniPersona, nombrePersona, apellidoPersona);
    }

    public Piloto() {

    }
}