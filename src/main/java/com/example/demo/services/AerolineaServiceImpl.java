package com.example.demo.services;
import com.example.demo.entities.Aerolinea;
import com.example.demo.repositories.AerolineaRepository;
import org.springframework.stereotype.Service;

@Service
public class AerolineaServiceImpl extends BaseServiceImpl<Aerolinea, Long> implements AerolineaService {

    public AerolineaServiceImpl(AerolineaRepository repository) {
        super(repository);
    }
}
