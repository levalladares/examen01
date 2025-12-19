package com.programacion.distribuida.db;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Entity
@Table(name="pagos")
@Getter@Setter
@ToString
public class Pago {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Integer fecha_pago;
    private BigDecimal monto_pago;
    @ManyToOne
    @JoinColumn(name = "prestamo_id")
    private Prestamo prestamo_id;

}
