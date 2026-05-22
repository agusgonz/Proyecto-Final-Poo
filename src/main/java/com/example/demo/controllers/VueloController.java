package com.example.demo.controllers;

import com.example.demo.entities.Vuelo;
import com.example.demo.services.VueloServiceImpl;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("api/v1/vuelos")
public class VueloController extends BaseControllerImpl<Vuelo, VueloServiceImpl, Long> {

    public VueloController(VueloServiceImpl servicio) {
        super(servicio);
    }

}