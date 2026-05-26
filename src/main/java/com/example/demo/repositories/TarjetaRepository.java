package com.example.demo.repositories;

import com.example.demo.entities.Tarjeta;
import org.springframework.stereotype.Repository;

@Repository
public interface TarjetaRepository extends BaseRepository<Tarjeta, Long> {
}
