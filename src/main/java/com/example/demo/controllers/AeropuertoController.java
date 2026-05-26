package com.example.demo.controllers;

import com.example.demo.dto.AeropuertoDTO;
import com.example.demo.entities.Aeropuerto;
import com.example.demo.mappers.AeropuertoMapper;
import com.example.demo.services.AeropuertoServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("api/v1/aeropuertos")
public class AeropuertoController extends BaseControllerImpl<Aeropuerto, AeropuertoServiceImpl, Long> {

    private final AeropuertoMapper mapper;

    public AeropuertoController(AeropuertoServiceImpl servicio, AeropuertoMapper mapper) {
        super(servicio);
        this.mapper = mapper;
    }

    @Override
    @GetMapping("")
    public ResponseEntity<?> getAll() {
        try {
            List<AeropuertoDTO> dtos = servicio.findAll().stream()
                    .map(mapper::toDTO)
                    .collect(Collectors.toList());
            return ResponseEntity.status(HttpStatus.OK).body(dtos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("{\"error\":\"Error, por favor intente más tarde.\"}");
        }
    }

}