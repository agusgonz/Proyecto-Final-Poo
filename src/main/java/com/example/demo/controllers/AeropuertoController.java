package com.example.demo.controllers;

import com.example.demo.entities.Aeropuerto;
import com.example.demo.services.AeropuertoServiceImpl;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("api/v1/aeropuertos")
public class AeropuertoController extends BaseControllerImpl<Aeropuerto, AeropuertoServiceImpl, Long> {

    public AeropuertoController(AeropuertoServiceImpl servicio) {
        super(servicio);
    }

}