package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AttributeOverride(name = "id", column = @Column(name = "numeroAvion"))
public class Avion extends Base implements Especificacion {

    @JoinColumn(name = "marcaAvion")
    private String marcaAvion;

    @OneToMany()
    @JoinColumn(name = "avion")
    private List<Asiento> asientos = new ArrayList<>();

    public Avion(String marcaAvion) {
        this.marcaAvion = marcaAvion;
    }

    public Avion() {
    }

    @Override
    public String tipoTurbina() {
        return "Marca turbina";
    }

    @Override
    public String tipoAvion() {
        return marcaAvion;
    }

}
