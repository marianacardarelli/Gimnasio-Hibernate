package org.example.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "pago")
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Column(name = "fecha", nullable = false)
    private LocalDate fecha;

    @Column(name = "concepto", length = 100)
    private String concepto;

    @Column(name = "importe", nullable = false, precision = 8, scale = 2)
    private BigDecimal importe;

    // Muchos pagos pertenecen a UN socio
    @ManyToOne(
            fetch = FetchType.EAGER,
            optional = false,
            cascade = CascadeType.PERSIST)
    @JoinColumn(name = "socio_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Socio socio;
}