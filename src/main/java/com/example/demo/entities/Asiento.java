package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
@Entity
@Table(name = "asiento")
@Getter
@Setter
@AttributeOverride(name = "id", column = @Column(name = "idAsiento"))
public class Asiento extends Base {

    @Column(name = "filaAsiento")
    private int filaAsiento;

    @Column(name = "letraAsiento")
    private char letraAsiento;

    @Enumerated(EnumType.STRING)
    @Column(name = "claseAsiento")
    private Clase claseAsiento;

    public Asiento() {
    }

    public Asiento(int filaAsiento, char letraAsiento, Clase claseAsiento) {
        this.filaAsiento = filaAsiento;
        this.letraAsiento = letraAsiento;
        this.claseAsiento = claseAsiento;
    }

}