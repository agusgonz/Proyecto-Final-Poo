package com.example.demo.dto;

import com.example.demo.entities.Clase;

public record TarifaDTO(
        Long numeroTarifa,
        int impuestoTarifa,
        int precioTarifa,
        Clase claseTarifa
) {}