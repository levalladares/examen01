package com.programacion.distribuida.db;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name ="prestamos")
@Getter@Setter
public class Prestamo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private BigDecimal monto_total;
    private BigDecimal tasa_interes;
    @Column(name = "cliente_id")
    public Integer clienteId;
}
