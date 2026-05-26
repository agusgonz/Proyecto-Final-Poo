package com.example.demo.mappers;

import com.example.demo.dto.AeropuertoDTO;
import com.example.demo.dto.AvionDTO;
import com.example.demo.dto.TarifaDTO;
import com.example.demo.dto.VueloDTO;
import com.example.demo.entities.Vuelo;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class VueloMapper {

    private final AeropuertoMapper aeropuertoMapper;
    private final TarifaMapper tarifaMapper;

    public VueloMapper(AeropuertoMapper aeropuertoMapper, TarifaMapper tarifaMapper) {
        this.aeropuertoMapper = aeropuertoMapper;
        this.tarifaMapper = tarifaMapper;
    }

    public VueloDTO toDTO(Vuelo vuelo) {
        if (vuelo == null) {
            return null;
        }

        List<AeropuertoDTO> escalasDTO = new ArrayList<>();
        if (vuelo.getEscalas() != null) {
            escalasDTO = vuelo.getEscalas().stream()
                    .map(aeropuertoMapper::toDTO)
                    .collect(Collectors.toList());
        }

        List<TarifaDTO> tarifasDTO = new ArrayList<>();
        if (vuelo.getTarifas() != null) {
            tarifasDTO = vuelo.getTarifas().stream()
                    .map(tarifaMapper::toDTO) // Corta el bucle porque TarifaDTO no vuelve a pedir el Vuelo
                    .collect(Collectors.toList());
        }

        AvionDTO avionDTO = null;
        if (vuelo.getAvion() != null) {
            avionDTO = new AvionDTO(
                    vuelo.getAvion().getId(),
                    vuelo.getAvion().getMarcaAvion()
            );
        }

        // 3. Construimos y retornamos el VueloDTO final
        return new VueloDTO(
                vuelo.getId(),
                avionDTO,
                vuelo.getPiloto(),
                vuelo.getFecha(),
                escalasDTO,
                vuelo.getAerolinea(),
                tarifasDTO
        );
    }
}