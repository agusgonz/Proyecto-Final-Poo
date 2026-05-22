package com.example.demo.services;

import com.example.demo.entities.Piloto;
import com.example.demo.repositories.PilotoRepository;
import org.springframework.stereotype.Service;

@Service
public class PilotoServiceImpl extends BaseServiceImpl<Piloto, Long> implements PilotoService {

    public PilotoServiceImpl(PilotoRepository repository) {
        super(repository);
    }
}
