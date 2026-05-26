package com.example.demo.services;
import com.example.demo.entities.Reserva;
import com.example.demo.repositories.ReservaRepository;
import org.springframework.stereotype.Service;

@Service
public class ReservaServiceImpl extends BaseServiceImpl<Reserva, Long> implements ReservaService {

    public ReservaServiceImpl(ReservaRepository repository) {
        super(repository);
    }
}
