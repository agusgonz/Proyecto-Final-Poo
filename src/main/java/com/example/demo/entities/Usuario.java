package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Usuario")
@Getter
@Setter
@AttributeOverride(name = "id", column = @Column(name = "numeroUsuario"))
public class Usuario extends Persona {

    @Column(name = "contrasenaUsuario")
    private String contrasenaUsuario;
    
    @Column(name = "correoElectronicoUsuario")
    private String correoElectronicoUsuario;
    
    @Transient
    private List<Tarjeta> tarjetas = new ArrayList<>();
    
    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL)
    private List<Consulta> consultas = new ArrayList<>();
    
    @Transient
    private Reserva reserva;
    
    public Usuario() {
    }

    public Usuario(String contrasenaUsuario, String correoElectronicoUsuario, Reserva reserva, int dniPersona, String nombrePersona, String apellidoPersona) {
        super(dniPersona, nombrePersona, apellidoPersona);
        this.contrasenaUsuario = contrasenaUsuario;
        this.correoElectronicoUsuario = correoElectronicoUsuario;
        this.reserva = reserva;
    }

    public Usuario(String contrasenaUsuario, String correoElectronicoUsuario, int dniPersona, String nombrePersona, String apellidoPersona) {
        super(dniPersona, nombrePersona, apellidoPersona);
        this.contrasenaUsuario = contrasenaUsuario;
        this.correoElectronicoUsuario = correoElectronicoUsuario;
    }
    
}
