package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@MappedSuperclass
@Getter
@Setter
public abstract class Persona extends Base {
    @Column(name = "dniPersona")
    protected int dniPersona;
    @Column(name = "nombrePersona")
    protected String nombrePersona;
    @Column(name = "apellidoPersona")
    protected String apellidoPersona;

    public Persona(int dniPersona, String nombrePersona, String apellidoPersona) {
        this.dniPersona = dniPersona;
        this.nombrePersona = nombrePersona;
        this.apellidoPersona = apellidoPersona;
    }

    public Persona() {
    }

}
