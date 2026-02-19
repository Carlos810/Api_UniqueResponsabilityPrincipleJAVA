package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "FACTURAS")
public class Factura {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "factura_seq")
    @SequenceGenerator(name = "factura_seq", sequenceName = "SEC_ID_FACTURA", allocationSize = 1)
    @Column(name = "ID_FACTURA", nullable = false)
    private Long idFactura;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "ID_CLIENTE",
            nullable = false,
            referencedColumnName = "ID_CLIENTE",
            foreignKey = @ForeignKey(name = "FK_ID_CLIENTE_FACTURA"))
    private Cliente cliente;

    @Column(name = "MONTO_TOTAL")
    private Double montoTotal;

    @Column(name = "FOLIO")
    private Integer folio;

    @Column(name = "ANIO")
    private Integer anio;

    @Column(name = "FECHA_FACTURA")
    private LocalDate fechaFactura;

    @Column(name = "ACTIVO")
    private Integer activo = 1;

    @OneToMany(mappedBy = "factura", cascade = CascadeType.ALL,  fetch = FetchType.LAZY)
    private List<Pago> pagos;

}
