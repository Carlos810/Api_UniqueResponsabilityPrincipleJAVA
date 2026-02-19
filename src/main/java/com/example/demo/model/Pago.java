package com.example.demo.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "PAGOS")
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "pago_seq")
    @SequenceGenerator(name = "pago_seq", sequenceName = "SEC_ID_PAGO", allocationSize = 1)
    @Column(name = "ID_PAGO", nullable = false)
    private Long idPago;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "ID_FACTURA",
            nullable = false,
            referencedColumnName = "ID_FACTURA",
            foreignKey = @ForeignKey(name = "FK_ID_FACTURA_PAGO"))
    private Factura factura;

    @Column(name = "MONTO")
    private Double monto;



    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "FECHA_PAGO")
    private LocalDate fechaPago;

    @Column(name = "ACTIVO")
    private Integer activo = 1;
}
