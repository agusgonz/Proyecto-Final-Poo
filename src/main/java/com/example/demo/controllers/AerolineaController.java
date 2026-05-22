package com.example.demo.controllers;

import com.example.demo.entities.Aerolinea;
import com.example.demo.services.AerolineaServiceImpl;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("api/v1/aerolineas")
public class AerolineaController extends BaseControllerImpl<Aerolinea, AerolineaServiceImpl, Long> {

    public AerolineaController(AerolineaServiceImpl servicio) {
        super(servicio);
    }

}