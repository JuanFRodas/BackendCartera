package com.cartera.empresa.service;

import com.cartera.empresa.entity.ClienteEntity;
import com.cartera.empresa.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<ClienteEntity> listarClientes() {
        return clienteRepository.findAll();
    }

    public ClienteEntity obtenerClientePorId(Long id) {
        return clienteRepository.findById(id).orElse(null);
    }

    public ClienteEntity guardarCliente(ClienteEntity cliente) {
        return clienteRepository.save(cliente);
    }
}
