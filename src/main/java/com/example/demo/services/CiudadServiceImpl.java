package com.example.demo.services;
import com.example.demo.entities.Ciudad;
import com.example.demo.repositories.CiudadRepository;
import org.springframework.stereotype.Service;

@Service
public class CiudadServiceImpl extends BaseServiceImpl<Ciudad, Long> implements CiudadService {

    public CiudadServiceImpl(CiudadRepository repository) {
        super(repository);
    }
}
