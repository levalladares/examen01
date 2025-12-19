package com.programacion.distribuida.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@ToString
public class ClienteDto {
    private Integer id;
    private String cedula;
    private String email;

    private BigDecimal montoTotal;
    private List<PrestamoDto> detallePrestamos;
}
