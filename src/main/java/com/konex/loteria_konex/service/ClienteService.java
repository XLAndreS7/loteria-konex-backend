package com.konex.loteria_konex.service;

import com.konex.loteria_konex.entity.Cliente;
import com.konex.loteria_konex.exception.ResourceNotFoundException;
import com.konex.loteria_konex.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * Servicio de gestionar con los clientes del sistema
 */
@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;

    /**
     * Registra un cliente en la base de datos
     * @param cliente contiene el nombre y correo del cliente
     * @return cliente guardado en la base de datos
     */
    public Cliente crearCliente(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    /**
     * obtiene un cliente existente por su id
     * @param id id único del cliente
     * @return cliente encontrado
     * @throws ResourceNotFoundException si el cliente no existe
     */
    public Cliente obtenerCliente(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado"));
    }

    /**
     * obtiene la lista de todos los clientes registrados
     * @return lista de clientes existentes
     */
    public List<Cliente> listarClientes() {
        return clienteRepository.findAll();
    }
}

