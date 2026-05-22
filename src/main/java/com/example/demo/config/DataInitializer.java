package com.example.demo.config;

import com.example.demo.entities.*;
import com.example.demo.repositories.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import jakarta.transaction.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final VueloRepository vueloRepository;
    private final AvionRepository avionRepository;
    private final PilotoRepository pilotoRepository;
    private final FechaRepository fechaRepository;
    private final AeropuertoRepository aeropuertoRepository;
    private final CiudadRepository ciudadRepository;

    public DataInitializer(VueloRepository vueloRepository, AvionRepository avionRepository,
                           PilotoRepository pilotoRepository, FechaRepository fechaRepository,
                           AeropuertoRepository aeropuertoRepository, CiudadRepository ciudadRepository) {
        this.vueloRepository = vueloRepository;
        this.avionRepository = avionRepository;
        this.pilotoRepository = pilotoRepository;
        this.fechaRepository = fechaRepository;
        this.aeropuertoRepository = aeropuertoRepository;
        this.ciudadRepository = ciudadRepository;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {

        // --- Ciudades ---
        Ciudad mendozaCiudad = new Ciudad();
        mendozaCiudad.setNombreCiudad("Mendoza");
        ciudadRepository.save(mendozaCiudad);

        Ciudad bsasCiudad = new Ciudad();
        mendozaCiudad.setNombreCiudad("Buenos Aires");
        ciudadRepository.save(bsasCiudad);

        Ciudad santiagoCiudad = new Ciudad();
        mendozaCiudad.setNombreCiudad("Santiago de Chile");
        ciudadRepository.save(santiagoCiudad);


        // --- Aeropuertos ---
        Aeropuerto mendoza = new Aeropuerto();
        mendoza.setNombreAeropuerto("Aeropuerto El Plumerillo");
        mendoza.setCiudad(mendozaCiudad);
        aeropuertoRepository.save(mendoza);

        Aeropuerto bsas = new Aeropuerto();
        bsas.setNombreAeropuerto("Aeroparque Jorge Newbery");
        bsas.setCiudad(bsasCiudad);
        aeropuertoRepository.save(bsas);

        Aeropuerto santiago = new Aeropuerto();
        santiago.setNombreAeropuerto("Aeropuerto Arturo Merino Benítez");
        santiago.setCiudad(santiagoCiudad);
        aeropuertoRepository.save(santiago);


        // --- Aviones, Pilotos y Fechas ---
        Avion boeing = new Avion();
        avionRepository.save(boeing);

        Piloto piloto1 = new Piloto();
        piloto1.setNombrePersona("Franco");
        piloto1.setApellidoPersona("Colapinto");
        piloto1.setDniPersona(43123456);
        pilotoRepository.save(piloto1);

        Fecha fechaVuelo = new Fecha();
        fechaVuelo.setFecha(new Date(2026, 12, 24));
        fechaRepository.save(fechaVuelo);

        // --- Vuelos ---
        Vuelo vuelo1 = new Vuelo(boeing, piloto1, fechaVuelo, "Aerolíneas Argentinas");
        ArrayList<Aeropuerto> escalasVuelo1 = new ArrayList<>();
        escalasVuelo1.add(mendoza);
        escalasVuelo1.add(bsas);
        vuelo1.setEscalas(escalasVuelo1);

        Vuelo vuelo2 = new Vuelo(boeing, piloto1, fechaVuelo, "LATAM");
        ArrayList<Aeropuerto> escalasVuelo2 = new ArrayList<>();
        escalasVuelo2.add(mendoza);
        escalasVuelo2.add(bsas);
        vuelo2.setEscalas(escalasVuelo2);

        vueloRepository.saveAll(List.of(vuelo1, vuelo2));

        System.out.println("---- ¡Datos de prueba cargados sin errores! ----");
    }
}