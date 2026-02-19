package com.example.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

// @Data es una anotación de Lombok que genera automáticamente:
// - Getters y Setters
// - toString()
// - equals() y hashCode()
// - Además, evita escribir todo ese código manualmente.
@Data

// Genera un constructor vacío (sin parámetros)
@NoArgsConstructor

// Genera un constructor con todos los parámetros
@AllArgsConstructor

// @Builder permite crear objetos usando el patrón Builder.
// Facilita instanciar objetos de forma más legible.
@Builder

// Indica que esta clase es una entidad JPA y se mapeará a una tabla de BD.
@Entity

// Especifica el nombre de la tabla a la que se mapeará en la base de datos.
@Table(name = "CLIENTES") // asi esta nombrada la tabla en sql oracle
public class Cliente {
    @Id
    //private Long id;
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "cliente_seq")

    @SequenceGenerator(
        name = "cliente_seq",
        sequenceName = "SEC_ID_CLIENTE",
        allocationSize = 1
    )

    /*
    * nullable: restriccion de llenar campo obligatoriamente
    * length: restinge el numero obligatorio igual a
    * */
    @Column(name= "ID_CLIENTE", nullable = false)
    private Long idCliente;

    @Column(name= "NOMBRE", nullable = false, length = 40)
    private String nombre;

    // Mapea APATERNO, obligatorio
    @Column(name = "APATERNO", nullable = false, length = 40)
    private String apellidoPaterno;

    // Mapea AMATERNO, este es opcional porque NO tiene nullable=false
    @Column(name = "AMATERNO", length = 40)
    private String apellidoMaterno;

    // Campo RFC opcional con longitud máxima de 13 caracteres
    @Column(name = "RFC", length = 13)
    private String rfc;

    // Mapea la columna FECHA_ALTA (DATE) y asigna la fecha actual por defecto
    @Column(name = "FECHA_ALTA")
    private LocalDate fechaAlta = LocalDate.now();

    // Campo ACTIVO obligatorio 1 = activo, 0 = inactivo.
    @Column(name = "ACTIVO", nullable = false)
    private Integer activo = 1;

    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Telefono> telefonos;


}
