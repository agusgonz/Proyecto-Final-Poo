package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "consulta")
@Getter
@Setter
@AttributeOverride(name = "id", column = @Column(name = "numeroConsulta"))
public class Consulta extends Base {
    
    @ManyToOne
    @JoinColumn(name = "usuario") 
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "vuelo")
    private Vuelo vuelo;
    
    public Consulta() {
    }

    public Consulta(Vuelo vuelo) {
        this.vuelo = vuelo;
    }

}