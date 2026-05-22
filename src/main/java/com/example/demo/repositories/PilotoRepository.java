package com.example.demo.repositories;

import com.example.demo.entities.Piloto;
import org.springframework.stereotype.Repository;

@Repository
public interface PilotoRepository extends BaseRepository<Piloto, Long> {
}
