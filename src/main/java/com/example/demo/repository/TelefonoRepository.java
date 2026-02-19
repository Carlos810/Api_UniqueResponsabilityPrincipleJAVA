package com.example.demo.repository;

import com.example.demo.model.Cliente;
import com.example.demo.model.Telefono;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TelefonoRepository extends JpaRepository<Telefono,Long> {
    //Puedes agregar metodos de busqueda personalizados aqui, ejm:
    List<Telefono> findByClienteIdCliente(Long idCliente);

    List<Telefono> findByActivo(Integer activo);
}
