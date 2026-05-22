package com.example.demo.services;
import com.example.demo.entities.Vuelo;
import com.example.demo.repositories.VueloRepository;
import org.springframework.stereotype.Service;

@Service
public class VueloServiceImpl extends BaseServiceImpl<Vuelo, Long> implements VueloService {

    public VueloServiceImpl(VueloRepository repository) {
        super(repository);
    }
}
