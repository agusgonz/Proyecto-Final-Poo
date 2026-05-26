package com.example.demo.config;

import com.example.demo.entities.*;
import com.example.demo.repositories.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import jakarta.transaction.Transactional;

import java.time.LocalDate;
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
    private final TarjetaRepository tarjetaRepository;

    public DataInitializer(VueloRepository vueloRepository, AvionRepository avionRepository,
                           PilotoRepository pilotoRepository, FechaRepository fechaRepository,
                           AeropuertoRepository aeropuertoRepository, CiudadRepository ciudadRepository,  TarjetaRepository tarjetaRepository) {
        this.vueloRepository = vueloRepository;
        this.avionRepository = avionRepository;
        this.pilotoRepository = pilotoRepository;
        this.fechaRepository = fechaRepository;
        this.aeropuertoRepository = aeropuertoRepository;
        this.ciudadRepository = ciudadRepository;
        this.tarjetaRepository = tarjetaRepository;

    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {

// ==========================================
        // 1. REGISTRO DE CIUDADES (Tierra y Star Wars)
        // ==========================================
        Ciudad mendozaC = crearCiudad("Mendoza");
        Ciudad CoruscantC = crearCiudad("Coruscant Prime");
        Ciudad TatooineC = crearCiudad("Mos Eisley");
        Ciudad NabooC = crearCiudad("Theed");
        Ciudad CorelliaC = crearCiudad("Coronet City");
        Ciudad TokioC = crearCiudad("Tokio");
        Ciudad LondresC = crearCiudad("Londres");

        // ==========================================
        // 2. REGISTRO DE AEROPUERTOS / PUERTOS ESPACIALES
        // ==========================================
        Aeropuerto elPlumerillo = crearAeropuerto("Aeropuerto El Plumerillo", mendozaC);
        Aeropuerto hanSoloPort = crearAeropuerto("Corellian Spaceport Terminal 4", CorelliaC);
        Aeropuerto jediTemple = crearAeropuerto("Coruscant Central Orbit Terminal", CoruscantC);
        Aeropuerto chalmunCantina = crearAeropuerto("Mos Eisley Spaceport Bay 94", TatooineC);
        Aeropuerto royalNaboo = crearAeropuerto("Theed Royal Spaceport", NabooC);
        Aeropuerto haneda = crearAeropuerto("Aeropuerto Internacional de Haneda", TokioC);
        Aeropuerto heathrow = crearAeropuerto("Aeropuerto de Londres-Heathrow", LondresC);

        // ==========================================
        // 3. REGISTRO DE AVIONES / NAVES ESTELARES
        // ==========================================
        Avion falcon = new Avion("Millennium Falcon YT-1300");
        Avion xWing = new Avion("Incom T-65 X-Wing");
        Avion starDestroyer = new Avion("Imperial Class Star Destroyer");
        Avion boeing = new Avion("Boeing 787 Dreamliner");
        avionRepository.saveAll(List.of(falcon, xWing, starDestroyer, boeing));

        // ==========================================
        // 4. REGISTRO DE PILOTOS DE LA FEDERACIÓN Y LA GALAXIA
        // ==========================================
        Piloto han = crearPiloto("Han", "Solo", 11111111);
        Piloto poe = crearPiloto("Poe", "Dameron", 22222222);
        Piloto wedge = crearPiloto("Wedge", "Antilles", 33333333);
        Piloto chewie = crearPiloto("Chewbacca", "TheWookiee", 44444444);
        Piloto colapinto = crearPiloto("Franco", "Colapinto", 43123456);
        Piloto skywalker = crearPiloto("Luke", "Skywalker", 55555555);

        // ==========================================
        // 5. REGISTRO DE CRONOGRAMAS / FECHAS (Año 2026)
        // ==========================================
        Fecha f1 = crearFecha(LocalDate.of(2026, 6, 15));
        Fecha f2 = crearFecha(LocalDate.of(2026, 7, 20));
        Fecha f3 = crearFecha(LocalDate.of(2026, 8, 5));
        Fecha f4 = crearFecha(LocalDate.of(2026, 12, 24));

        // ==========================================
        // 6. CREACIÓN Y GENERACIÓN DE LOS 10 VUELOS
        // ==========================================
        List<Vuelo> nuevosVuelos = new ArrayList<>();

        // Vuelo 1: El escape clásico
        Vuelo v1 = new Vuelo(falcon, han, f1, "Corellian Logistics Corp");
        v1.setEscalas(new ArrayList<>(List.of(hanSoloPort, chalmunCantina)));
        agregarTarifas(v1, 45000, 150000, 90000, 320000);
        nuevosVuelos.add(v1);

        // Vuelo 2: Ruta diplomática espacial
        Vuelo v2 = new Vuelo(starDestroyer, chewie, f1, "Imperial Shuttle Services");
        v2.setEscalas(new ArrayList<>(List.of(jediTemple, royalNaboo)));
        agregarTarifas(v2, 60000, 250000, 120000, 500000);
        nuevosVuelos.add(v2);

        // Vuelo 3: El salto Intercontinental de la Tierra
        Vuelo v3 = new Vuelo(boeing, colapinto, f4, "Aerolíneas Argentinas");
        v3.setEscalas(new ArrayList<>(List.of(elPlumerillo, heathrow)));
        agregarTarifas(v3, 21000, 90000, 42000, 190000);
        nuevosVuelos.add(v3);

        // Vuelo 4: Escuadrón de ataque comercial
        Vuelo v4 = new Vuelo(xWing, poe, f2, "Resistance Transport");
        v4.setEscalas(new ArrayList<>(List.of(jediTemple, hanSoloPort)));
        agregarTarifas(v4, 30000, 110000, 70000, 240000);
        nuevosVuelos.add(v4);

        // Vuelo 5: De Mendoza a las Estrellas
        Vuelo v5 = new Vuelo(falcon, wedge, f3, "Galactic Republic Airways");
        v5.setEscalas(new ArrayList<>(List.of(elPlumerillo, jediTemple)));
        agregarTarifas(v5, 85000, 380000, 150000, 750000);
        nuevosVuelos.add(v5);

        // Vuelo 6: Ruta comercial terrestre-galácticaoriental
        Vuelo v6 = new Vuelo(boeing, colapinto, f2, "LATAM Galaxy");
        v6.setEscalas(new ArrayList<>(List.of(haneda, royalNaboo)));
        agregarTarifas(v6, 40000, 180000, 95000, 410000);
        nuevosVuelos.add(v6);

        // Vuelo 7: El contrabando de especias alternativo
        Vuelo v7 = new Vuelo(falcon, han, f3, "Hutt Cartel Express");
        v7.setEscalas(new ArrayList<>(List.of(chalmunCantina, CorelliaC.getAeropuertos() != null ? hanSoloPort : chalmunCantina)));
        v7.setEscalas(new ArrayList<>(List.of(chalmunCantina, hanSoloPort)));
        agregarTarifas(v7, 50000, 200000, 110000, 450000);
        nuevosVuelos.add(v7);

        // Vuelo 8: Vuelo de entrenamiento Jedi
        Vuelo v8 = new Vuelo(xWing, skywalker, f1, "New Jedi Order Transport");
        v8.setEscalas(new ArrayList<>(List.of(jediTemple, royalNaboo)));
        agregarTarifas(v8, 35000, 130000, 75000, 290000);
        nuevosVuelos.add(v8);

        // Vuelo 9: Cruce transatlántico estándar
        Vuelo v9 = new Vuelo(boeing, wedge, f4, "British Airways");
        v9.setEscalas(new ArrayList<>(List.of(heathrow, haneda)));
        agregarTarifas(v9, 25000, 115000, 50000, 230000);
        nuevosVuelos.add(v9);

        // Vuelo 10: La gran carrera galáctica de Kessel
        Vuelo v10 = new Vuelo(falcon, skywalker, f2, "Skywalker Podracing Cargo");
        v10.setEscalas(new ArrayList<>(List.of(chalmunCantina, jediTemple)));
        agregarTarifas(v10, 99000, 499000, 200000, 999000);
        nuevosVuelos.add(v10);

        // Guardado masivo final indexando las relaciones cruzadas en cascada
        vueloRepository.saveAll(nuevosVuelos);

        System.out.println("---- ¡Base de datos poblada con 10 vectores estelares exitosamente! ----");
    }

    // ==========================================
    // MÉTODOS AUXILIARES PARA REDUCIR CÓDIGO REPETITIVO
    // ==========================================
    private Ciudad crearCiudad(String nombre) {
        Ciudad c = new Ciudad();
        c.setNombreCiudad(nombre);
        return ciudadRepository.save(c);
    }

    private Aeropuerto crearAeropuerto(String nombre, Ciudad ciudad) {
        Aeropuerto a = new Aeropuerto();
        a.setNombreAeropuerto(nombre);
        a.setCiudad(ciudad);
        return aeropuertoRepository.save(a);
    }

    private Piloto crearPiloto(String nombre, String apellido, int dni) {
        Piloto p = new Piloto();
        p.setNombrePersona(nombre);
        p.setApellidoPersona(apellido);
        p.setDniPersona(dni);
        return pilotoRepository.save(p);
    }

    private Fecha crearFecha(LocalDate localDate) {
        Fecha f = new Fecha();
        // Nota: Asegurate de mapear tu entidad Fecha para usar LocalDate o Date según corresponda.
        // Si usás java.util.Date clásico, podés transformarlo usando java.sql.Date.valueOf(localDate)
        f.setFecha(java.sql.Date.valueOf(localDate));
        return fechaRepository.save(f);
    }

    private void agregarTarifas(Vuelo v, double impE, double preE, double impB, double preB) {
        Tarifa economica = new Tarifa((int)impE, (int)preE, Clase.ECONOMY, v);
        Tarifa ejecutiva = new Tarifa((int)impB, (int)preB, Clase.BUSINESS, v);
        v.getTarifas().add(economica);
        v.getTarifas().add(ejecutiva);
    }

}