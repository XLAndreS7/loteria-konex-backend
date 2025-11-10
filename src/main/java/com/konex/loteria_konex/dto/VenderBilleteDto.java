package com.konex.loteria_konex.dto;

import lombok.*;

/**
 * dto para vender un billete creado,
 * uniendolo con un cliente específico.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VenderBilleteDto {
    
    private Long clienteId;
}

