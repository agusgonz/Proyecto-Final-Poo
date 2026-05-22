package com.example.demo.controllers;

import com.example.demo.entities.Piloto;
import com.example.demo.services.PilotoServiceImpl;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("api/v1/pilotos")
public class PilotoController extends BaseControllerImpl<Piloto, PilotoServiceImpl, Long> {

    public PilotoController(PilotoServiceImpl servicio) {
        super(servicio);
    }

}