package com.konex.loteria_konex.dto;

import lombok.*;
import java.time.LocalDate;

/**
 * dto para crear un nuevo sorteo.
 * Contiene el nombre del sorteo y su fecha.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CrearSorteoDto {
    
    private String nombre;
    private LocalDate fecha;
}

