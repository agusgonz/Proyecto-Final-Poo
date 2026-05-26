package com.example.demo.mappers;

import com.example.demo.dto.AeropuertoDTO;
import com.example.demo.dto.CiudadDTO;
import com.example.demo.entities.Aeropuerto;
import org.springframework.stereotype.Component;

@Component
public class AeropuertoMapper {

    public AeropuertoDTO toDTO(Aeropuerto aeropuerto) {
        if (aeropuerto == null) {
            return null;
        }

        // 1. Mapeamos de forma segura la ciudad interna si existe
        CiudadDTO ciudadDTO = null;
        if (aeropuerto.getCiudad() != null) {
            ciudadDTO = new CiudadDTO(
                    aeropuerto.getCiudad().getId(), // Asumiendo que hereda 'id' de Base
                    aeropuerto.getCiudad().getNombreCiudad() // Cambia al getter real de tu entidad Ciudad
            );
        }

        // 2. Construimos y retornamos el DTO del aeropuerto
        return new AeropuertoDTO(
                aeropuerto.getId(), // Viene de la clase Base
                aeropuerto.getNombreAeropuerto(),
                ciudadDTO
        );
    }
}