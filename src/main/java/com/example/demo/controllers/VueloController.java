package com.example.demo.controllers;

import com.example.demo.dto.VueloDTO;
import com.example.demo.entities.Vuelo;
import com.example.demo.mappers.VueloMapper;
import com.example.demo.services.VueloServiceImpl;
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
@RequestMapping("api/v1/vuelos")
public class VueloController extends BaseControllerImpl<Vuelo, VueloServiceImpl, Long> {

    private final VueloMapper mapper;

    public VueloController(VueloServiceImpl servicio,  VueloMapper mapper) {
        super(servicio);
        this.mapper = mapper;
    }

    @Override
    @GetMapping("")
    public ResponseEntity<?> getAll() {
        try {
            List<VueloDTO> dtos = servicio.findAll().stream()
                    .map(mapper::toDTO)
                    .collect(Collectors.toList());
            return ResponseEntity.status(HttpStatus.OK).body(dtos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("{\"error\":\"Error, por favor intente más tarde.\"}");
        }
    }

}