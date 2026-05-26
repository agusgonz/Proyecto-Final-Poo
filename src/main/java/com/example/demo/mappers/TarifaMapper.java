package com.example.demo.mappers;

import com.example.demo.dto.TarifaDTO;
import com.example.demo.entities.Tarifa;
import org.springframework.stereotype.Component;

@Component
public class TarifaMapper {

    public TarifaDTO toDTO(Tarifa tarifa) {
        if (tarifa == null) {
            return null;
        }

        return new TarifaDTO(
                tarifa.getId(), // Viene de Base, sobreescrito como numeroTarifa
                tarifa.getImpuestoTarifa(),
                tarifa.getPrecioTarifa(),
                tarifa.getClaseTarifa()
        );
    }
}