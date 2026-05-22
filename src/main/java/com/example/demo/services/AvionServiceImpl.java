package com.example.demo.services;
import com.example.demo.entities.Avion;
import com.example.demo.repositories.AvionRepository;
import org.springframework.stereotype.Service;

@Service
public class AvionServiceImpl extends BaseServiceImpl<Avion, Long> implements AvionService {

    public AvionServiceImpl(AvionRepository repository) {
        super(repository);
    }
}
