package com.example.demo.services;

import com.example.demo.entities.Fecha;
import com.example.demo.repositories.FechaRepository;
import org.springframework.stereotype.Service;

@Service
public class FechaServiceImpl extends BaseServiceImpl<Fecha, Long> implements FechaService {

    public FechaServiceImpl(FechaRepository repository) {
        super(repository);
    }
}
