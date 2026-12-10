package org.example.models;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "socio")
public class Socio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Column(name = "nombre", nullable = false, length = 80)
    private String nombre;

    @Column(name = "plan", nullable = false, length = 20)
    private String plan;

    @Column(name = "telefono", length = 20)
    private String telefono;

    // Completamos la relación bidireccional: UN socio tiene MUCHOS pagos
    @OneToMany(mappedBy = "socio",
            fetch = FetchType.EAGER,
            cascade = CascadeType.PERSIST)
    private List<Pago> pagos = new ArrayList<>();
}