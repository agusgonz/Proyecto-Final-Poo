package com.example.demo.controllers;

import com.example.demo.entities.Piloto;
import com.example.demo.entities.Usuario;
import com.example.demo.services.PilotoServiceImpl;
import com.example.demo.services.UsuarioServiceImpl;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("api/v1/usuarios")
public class UsuarioController extends BaseControllerImpl<Usuario, UsuarioServiceImpl, Long> {

    public UsuarioController(UsuarioServiceImpl servicio) {
        super(servicio);
    }

}