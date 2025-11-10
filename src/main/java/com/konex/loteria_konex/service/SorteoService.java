package com.konex.loteria_konex.service;

import com.konex.loteria_konex.dto.CrearBilleteDto;
import com.konex.loteria_konex.dto.CrearSorteoDto;
import com.konex.loteria_konex.entity.Billete;
import com.konex.loteria_konex.entity.EstadoBillete;
import com.konex.loteria_konex.entity.Sorteo;
import com.konex.loteria_konex.exception.ResourceNotFoundException;
import com.konex.loteria_konex.repository.BilleteRepository;
import com.konex.loteria_konex.repository.SorteoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

/**
 * aca esta toda la lógica de creación, listado y generación de billetes asociados
 */
@Service
@RequiredArgsConstructor
public class SorteoService {

    private final SorteoRepository sorteoRepository;
    private final BilleteRepository billeteRepository;

    /**
     * crea un nuevo sorteo en la base de datos
     * @param dto Objeto con los datos del sorteo 
     * @return Sorteo guardado en la base de datos
     */
    public Sorteo crearSorteo(CrearSorteoDto dto) {
        Sorteo s = Sorteo.builder()
                .nombre(dto.getNombre())
                .fecha(dto.getFecha())
                .build();
        return sorteoRepository.save(s);
    }

    /**
     * lista todos los sorteos existentes en el sistema
     * @return lista de sorteos registrados
     */
    public List<Sorteo> listarSorteos() {
        return sorteoRepository.findAll();
    }

    /**
     * crea varios billetes asociados a un sorteo
     * Cada billete se guarda en diponible
     * @param sorteoId id del sorteo se une en los billetes
     * @param billetesDto lista de billetes con número y precio
     * @return lista de billetes creados
     * @throws ResourceNotFoundException si el sorteo no existe
     */
    @Transactional
    public List<Billete> crearBilletesEnSorteo(Long sorteoId, List<CrearBilleteDto> billetesDto) {
        Sorteo s = sorteoRepository.findById(sorteoId)
                .orElseThrow(() -> new ResourceNotFoundException("Sorteo no encontrado"));

        for (CrearBilleteDto bDto : billetesDto) {
            Billete b = Billete.builder()
                    .numero(bDto.getNumero())
                    .precio(bDto.getPrecio())
                    .estado(EstadoBillete.DISPONIBLE)
                    .sorteo(s)
                    .build();

            
            billeteRepository.save(b);

            s.getBilletes().add(b);
        }

        return s.getBilletes();
    }
}
