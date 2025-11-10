package com.konex.loteria_konex.controller;

import com.konex.loteria_konex.dto.CrearBilleteDto;
import com.konex.loteria_konex.dto.CrearSorteoDto;
import com.konex.loteria_konex.entity.Billete;
import com.konex.loteria_konex.entity.Sorteo;
import com.konex.loteria_konex.service.SorteoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * controlador para gestionar los sorteos
 */
@RestController
@RequestMapping("/api/sorteos")
@RequiredArgsConstructor
public class SorteoController {

    private final SorteoService sorteoService;

    /**
     * crea un sorteo en el sistema
     * @param dto sorteo con nombre y fecha
     * @return sorteo creado
     */
    @PostMapping
    public ResponseEntity<Sorteo> crearSorteo(@RequestBody CrearSorteoDto dto) {
        Sorteo s = sorteoService.crearSorteo(dto);
        return ResponseEntity.ok(s);
    }

    /**
     * el listado de todos los sorteos registrados
     * @return lista de sorteos
     */
    @GetMapping
    public ResponseEntity<List<Sorteo>> listarSorteos() {
        return ResponseEntity.ok(sorteoService.listarSorteos());
    }

    /**
     * crea billetes dentro de un sorteo existente
     * @param id id del sorteo
     * @param billetes lista de billetes con numero y precio
     * @return lista de billetes creados
     */
    @PostMapping("/{id}/billetes")
    public ResponseEntity<List<Billete>> crearBilletes(
            @PathVariable Long id,
            @RequestBody List<CrearBilleteDto> billetes) {
        List<Billete> creados = sorteoService.crearBilletesEnSorteo(id, billetes);
        return ResponseEntity.ok(creados);
    }
}

