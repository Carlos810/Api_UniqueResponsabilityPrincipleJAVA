package com.example.demo.service;

import com.example.demo.model.Cliente;
import com.example.demo.model.Telefono;
import com.example.demo.repository.TelefonoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TelefonoService {

    private final TelefonoRepository telefonoRepository;

    public TelefonoService(TelefonoRepository telefonoRepository){

        this.telefonoRepository = telefonoRepository;
    }

    public List<Telefono> findAll(){
        return telefonoRepository.findAll();
    }

    public Optional<Telefono> findById(Long id){ return telefonoRepository.findById(id);}

    //Metodo para guardar telefono
    public Telefono save(Telefono telefono){
        //Logoica: podrias validar el formato del numero de telefono antes de guardar
        return telefonoRepository.save(telefono) ;
    }

//    public void deleteById(Long id){
//        telefonoRepository.deleteById(id);}



    public void activar(Long id) {
        Telefono telefono = telefonoRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Telefono no encontrado: " + id));

        telefono.setActivo(1);
        telefonoRepository.save(telefono);
    }
    public void inactivar(Long id) {  // 1 usage
        // Busca el cliente; si no lo encuentra, lanza excepción.
        Telefono telefono = telefonoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ID inválido: " + id));

        // Cambia el estado a inactivo.
        telefono.setActivo(0);

        // Guarda el cambio en la BD.
        telefonoRepository.save(telefono);
    }
    // Regresa únicamente clientes activos (ACTIVO = 1)
    public List<Telefono> findActivos() {  // 1 usage
        return telefonoRepository.findByActivo(1);
    }

    // Regresa únicamente clientes inactivos (ACTIVO = 0)
    public List<Telefono> findInactivos() {  // 1 usage
        return telefonoRepository.findByActivo(0);
    }
}
