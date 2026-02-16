package com.example.demo.service;

import com.example.demo.model.Telefono;
import com.example.demo.repository.TelefonoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TelefonoService {

    private final TelefonoRepository telefonoRespository;

    public TelefonoService(TelefonoRepository telefonoRespository){

        this.telefonoRespository = telefonoRespository;
    }

    public List<Telefono> findAll(){
        return telefonoRespository.findAll();
    }

    public Optional<Telefono> findById(Long id){ return telefonoRespository.findById(id);}

    //Metodo para guardar telefono
    public Telefono save(Telefono telefono){
        //Logoica: podrias validar el formato del numero de telefono antes de guardar
        return telefonoRespository.save(telefono) ;
    }

    public void deleteById(Long id){telefonoRespository.deleteById(id);}

}
