package com.example.demo.repositories;

import com.example.demo.entities.Vuelo;
import org.springframework.stereotype.Repository;

@Repository
public interface VueloRepository extends BaseRepository<Vuelo, Long> {
}
