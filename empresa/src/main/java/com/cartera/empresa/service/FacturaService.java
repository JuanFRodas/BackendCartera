package com.cartera.empresa.service;

import com.cartera.empresa.entity.FacturaEntity;
import com.cartera.empresa.repository.FacturaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class FacturaService {

    private final FacturaRepository facturaRepository;
    private final CuotaService cuotaService;

    public FacturaService(FacturaRepository facturaRepository, CuotaService cuotaService) {
        this.facturaRepository = facturaRepository;
        this.cuotaService = cuotaService;
    }

    @Transactional
    public FacturaEntity guardarFactura(FacturaEntity factura) {
        FacturaEntity facturaGuardada = facturaRepository.save(factura);
        cuotaService.generarCuotas(facturaGuardada);
        return facturaGuardada;
    }

    public List<FacturaEntity> listarFacturas() {
        return facturaRepository.findAll();
    }

    public List<FacturaEntity> listarFacturasPorCliente(Long idCliente) {
        return facturaRepository.findByCliente_IdCliente(idCliente);
    }
}
