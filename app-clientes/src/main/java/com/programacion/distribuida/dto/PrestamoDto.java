package com.programacion.distribuida.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
public class PrestamoDto {

    private Integer id;
    private BigDecimal montoTotal;
    private BigDecimal tasaInteres;
    private Integer clienteId;
}
