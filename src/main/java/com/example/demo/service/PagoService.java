package com.example.demo.service;

import com.example.demo.model.Pago;
import com.example.demo.repository.PagoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PagoService {

    private final PagoRepository repository;

    public PagoService(PagoRepository repository) {
        this.repository = repository;
    }

    public List<Pago> findAll() {
        return repository.findAll();
    }

    public Optional<Pago> findById(Long id) {
        return repository.findById(id);
    }

    public Pago save(Pago pago) {
        return repository.save(pago);
    }

    // BORRADO LOGICO
    public void inactivar(Long id) {
        Pago p = repository.findById(id).orElseThrow();
        p.setActivo(0);
        repository.save(p);
    }

    public void activar(Long id) {
        Pago p = repository.findById(id).orElseThrow();
        p.setActivo(1);
        repository.save(p);
    }
    public List<Pago> findByActivo(Integer activo) {
        return repository.findByActivo(activo);
    }
}
