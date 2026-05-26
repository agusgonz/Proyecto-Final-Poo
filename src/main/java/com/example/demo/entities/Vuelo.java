package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "vuelo")
@Getter
@Setter
@AttributeOverride(name = "id", column = @Column(name = "numeroVuelo"))
public class Vuelo extends Base {
    
    @ManyToOne
    @JoinColumn(name = "avion")
    private Avion avion;
    
    @Column(name = "aerolinea")
    private String aerolinea;
    
    @ManyToOne
    @JoinColumn(name = "piloto")
    private Piloto piloto;
    
    @ManyToOne
    @JoinColumn(name = "fecha")
    private Fecha fecha;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "vuelo_escala",
            joinColumns = @JoinColumn(name = "numero_vuelo"),
            inverseJoinColumns = @JoinColumn(name = "id_aeropuerto")
    )
    private List<Aeropuerto> escalas;
    
    @OneToMany(mappedBy = "vuelo", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Tarifa> tarifas = new ArrayList<>();
    
    public Vuelo() {
    }

    public Vuelo(Avion avion, Piloto piloto, Fecha fecha, String aerolinea) {
        this.avion = avion;
        this.piloto = piloto;
        this.fecha = fecha;
        this.aerolinea = aerolinea;
    }

    public void addTarifa(Tarifa tarifa) {
        this.tarifas.add(tarifa);
        tarifa.setVuelo(this);
    }
    

}