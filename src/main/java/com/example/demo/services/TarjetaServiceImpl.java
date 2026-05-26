package com.example.demo.services;

import com.example.demo.entities.Tarjeta;
import com.example.demo.repositories.TarjetaRepository;
import org.springframework.stereotype.Service;

@Service
public class TarjetaServiceImpl extends BaseServiceImpl<Tarjeta, Long> implements TarjetaService {

    public TarjetaServiceImpl(TarjetaRepository repository) {
        super(repository);
    }
}
