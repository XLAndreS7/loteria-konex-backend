package com.konex.loteria_konex.controller;

import com.konex.loteria_konex.dto.VenderBilleteDto;
import com.konex.loteria_konex.entity.Billete;
import com.konex.loteria_konex.service.BilleteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * controlador para gestionar los billetes
 */
@RestController
@RequestMapping("/api/billetes")
@RequiredArgsConstructor
public class BilleteController {

    private final BilleteService billeteService;

    /**
     * marca un billete como vendido y lo une a un cliente
     * @param billeteId id del billete
     * @param dto el id del cliente comprador
     * @return Billete actualizado como vendido
     */
    @PostMapping("/{billeteId}/vender")
    public ResponseEntity<Billete> venderBillete(
            @PathVariable Long billeteId,
            @RequestBody VenderBilleteDto dto) {
        Billete vendido = billeteService.venderBillete(billeteId, dto.getClienteId());
        return ResponseEntity.ok(vendido);
    }

    /**
     * Lista los billetes asociados a un cliente
     * @param clienteId id del cliente
     * @return lista de billetes comprados
     */
    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<Billete>> obtenerPorCliente(@PathVariable Long clienteId) {
        return ResponseEntity.ok(billeteService.obtenerBilletesPorCliente(clienteId));
    }

    /**
     * lista los billetes disponibles como no vendidos en un sorteo
     * @param sorteoId id del sorteo
     * @return Lista de billetes disponibles
     */
    @GetMapping("/sorteo/{sorteoId}/disponibles")
    public ResponseEntity<List<Billete>> obtenerDisponiblesPorSorteo(@PathVariable Long sorteoId) {
        return ResponseEntity.ok(billeteService.obtenerBilletesDisponiblesPorSorteo(sorteoId));
    }
}

