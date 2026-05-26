package com.example.demo.controllers;

import com.example.demo.entities.Reserva;
import com.example.demo.services.ReservaServiceImpl;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("api/v1/reservas")
public class ReservaController extends BaseControllerImpl<Reserva, ReservaServiceImpl, Long> {

    public ReservaController(ReservaServiceImpl servicio) {
        super(servicio);
    }

}