package com.example.demo.service;

import com.example.demo.model.Factura;
import com.example.demo.repository.FacturaRepository;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Optional;

@Service
public class FacturaService {

    private final FacturaRepository repository;

    public FacturaService(FacturaRepository repository) {
        this.repository = repository;
    }

    public List<Factura> findAll() {
        return repository.findAll();
    }

    public Optional<Factura> findById(Long id) {
        return repository.findById(id);
    }

    public Factura save(Factura factura) {
        return repository.save(factura);
    }

    // BORRADO LOGICO
    public void inactivar(Long id) {
        Factura f = repository.findById(id).orElseThrow();
        f.setActivo(0);
        repository.save(f);
    }

    public void activar(Long id) {
        Factura f = repository.findById(id).orElseThrow();
        f.setActivo(1);
        repository.save(f);
    }
    public List<Factura> findByActivo(Integer activo) {
        return repository.findByActivo(activo);
    }
}
