package com.konex.loteria_konex.dto;

import lombok.*;

/**
 * dto para registrar nuevos billetes dentro de un sorteo.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CrearBilleteDto {
    
    private String numero;
    private Double precio;
}

