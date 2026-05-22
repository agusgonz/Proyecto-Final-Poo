package com.example.demo.controllers;

import com.example.demo.entities.Ciudad;
import com.example.demo.services.CiudadServiceImpl;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("api/v1/ciudades")
public class CiudadController extends BaseControllerImpl<Ciudad, CiudadServiceImpl, Long> {

    public CiudadController(CiudadServiceImpl servicio) {
        super(servicio);
    }

}