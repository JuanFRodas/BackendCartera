package com.cartera.empresa.controller;

import com.cartera.empresa.entity.FacturaEntity;
import com.cartera.empresa.service.FacturaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/facturas")
@CrossOrigin(origins = "http://localhost:5173")
public class FacturaController {

    private final FacturaService facturaService;

    public FacturaController(FacturaService facturaService) {
        this.facturaService = facturaService;
    }

    // Crear una nueva factura
    @PostMapping
    public FacturaEntity crearFactura(@RequestBody FacturaEntity factura) {
        return facturaService.guardarFactura(factura);
    }

    // Listar todas las facturas
    @GetMapping
    public List<FacturaEntity> listarFacturas() {
        return facturaService.listarFacturas();
    }

    // Listar facturas de un cliente específico
    @GetMapping("/cliente/{idCliente}")
    public List<FacturaEntity> listarFacturasPorCliente(@PathVariable Long idCliente) {
        return facturaService.listarFacturasPorCliente(idCliente);
    }
}
