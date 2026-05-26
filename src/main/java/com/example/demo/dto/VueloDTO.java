package com.example.demo.dto;

import com.example.demo.entities.Fecha;
import com.example.demo.entities.Piloto;

import java.util.List;

public record VueloDTO(
    Long id,
    AvionDTO avion,
    Piloto piloto,
    Fecha fecha,
    List<AeropuertoDTO> escalas,
    String aerolinea,
    List<TarifaDTO> tarifas
) {}
