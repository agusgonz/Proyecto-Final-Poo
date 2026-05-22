package com.example.demo.services;
import com.example.demo.entities.Aeropuerto;
import com.example.demo.repositories.AeropuertoRepository;
import org.springframework.stereotype.Service;

@Service
public class AeropuertoServiceImpl extends BaseServiceImpl<Aeropuerto, Long> implements AeropuertoService {

    public AeropuertoServiceImpl(AeropuertoRepository repository) {
        super(repository);
    }
}
