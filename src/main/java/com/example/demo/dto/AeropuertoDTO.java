package com.example.demo.dto;

public record AeropuertoDTO(
        Long id,
        String nombreAeropuerto,
        CiudadDTO ciudad
) {}
