package com.konex.loteria_konex.controller;

import com.konex.loteria_konex.entity.Cliente;
import com.konex.loteria_konex.service.ClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * controlador para gestionar clientes.
 */
@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;

    /**
     * registra un cliente en la base de datos
     * @param cliente cliente con nombre y correo
     * @return cliente creado
     */
    @PostMapping
    public ResponseEntity<Cliente> crearCliente(@RequestBody Cliente cliente) {
        return ResponseEntity.ok(clienteService.crearCliente(cliente));
    }

    /**
     * los datos de un cliente por su id
     * @param id id del cliente
     * @return cliente encontrado
     */
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> obtenerCliente(@PathVariable Long id) {
        return ResponseEntity.ok(clienteService.obtenerCliente(id));
    }

    /**
     * lista todos los clientes registrados
     * @return lista de clientes
     */
    @GetMapping
    public ResponseEntity<List<Cliente>> listarClientes() {
        return ResponseEntity.ok(clienteService.listarClientes());
    }
}

