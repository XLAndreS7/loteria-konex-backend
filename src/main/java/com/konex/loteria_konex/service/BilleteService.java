package com.konex.loteria_konex.service;

import com.konex.loteria_konex.entity.Billete;
import com.konex.loteria_konex.entity.Cliente;
import com.konex.loteria_konex.entity.EstadoBillete;
import com.konex.loteria_konex.exception.ResourceNotFoundException;
import com.konex.loteria_konex.repository.BilleteRepository;
import com.konex.loteria_konex.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

/**
 * la lógica de negocio de los billetes, incluyendo la venta, consulta por cliente
 * y busqueda de billetes disponibles por sorteo
 */
@Service
@RequiredArgsConstructor
public class BilleteService {

    private final BilleteRepository billeteRepository;
    private final ClienteRepository clienteRepository;

    /**
     * un billete vendido y lo asocia a un cliente existente
     * @param billeteId id del billete que se desea vender
     * @param clienteId id del cliente que realiza la compra
     * @return Billete actualizado con estado vendido y asociado al cliente
     * @throws ResourceNotFoundException si el billete o el cliente no existen
     * @throws IllegalStateException si el billete ya fue vendido anteriormente
     */
    @Transactional
    public Billete venderBillete(Long billeteId, Long clienteId) {
        Billete billete = billeteRepository.findById(billeteId)
                .orElseThrow(() -> new ResourceNotFoundException("Billete no encontrado"));

        if (billete.getEstado() == EstadoBillete.VENDIDO) {
            throw new IllegalStateException("El billete ya ha sido vendido");
        }

        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado"));

        billete.setCliente(cliente);
        billete.setEstado(EstadoBillete.VENDIDO);

        return billeteRepository.save(billete);
    }

    /**
     * todos los billetes comprados por un cliente específico
     * @param clienteId id del cliente
     * @return lista de billetes asociados al cliente
     */
    public List<Billete> obtenerBilletesPorCliente(Long clienteId) {
        return billeteRepository.findByClienteId(clienteId);
    }

    /**
     * devuelve los billetes disponibles no vendidos de un sorteo
     * @param sorteoId id del sorteo
     * @return lista de billetes con estado DISPONIBLE
     */
    public List<Billete> obtenerBilletesDisponiblesPorSorteo(Long sorteoId) {
        return billeteRepository.findBySorteoIdAndEstado(sorteoId, EstadoBillete.DISPONIBLE);
    }
}

