package com.konex.loteria_konex.service;


import com.konex.loteria_konex.dto.CrearSorteoDto;
import com.konex.loteria_konex.entity.Sorteo;
import com.konex.loteria_konex.repository.SorteoRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.time.LocalDate;


class SorteoServiceTest {

    @Test
    void crearSorteo_debeGuardarSorteoCorrectamente() {
        SorteoRepository mockRepo = Mockito.mock(SorteoRepository.class);
        SorteoService service = new SorteoService(mockRepo, null);

        CrearSorteoDto dto = new CrearSorteoDto("Sorteo Prueba", LocalDate.now());
        Sorteo esperado = Sorteo.builder().nombre(dto.getNombre()).fecha(dto.getFecha()).build();
        when(mockRepo.save(Mockito.any(Sorteo.class))).thenReturn(esperado);

        Sorteo resultado = service.crearSorteo(dto);
        assertEquals("Sorteo Prueba", resultado.getNombre());
    }
}
