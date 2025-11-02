package com.cartera.empresa.controller;

import com.cartera.empresa.entity.ClienteEntity;
import com.cartera.empresa.service.ClienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
@CrossOrigin(origins = "http://localhost:5173") // Permitir conexión desde React
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    // Listar todos los clientes
    @GetMapping
    public List<ClienteEntity> listarClientes() {
        return clienteService.listarClientes();
    }

    // Buscar un cliente por su ID
    @GetMapping("/{id}")
    public ClienteEntity obtenerCliente(@PathVariable Long id) {
        return clienteService.obtenerClientePorId(id);
    }

    // Crear un nuevo cliente
    @PostMapping
    public ClienteEntity crearCliente(@RequestBody ClienteEntity cliente) {
        return clienteService.guardarCliente(cliente);
    }
}
