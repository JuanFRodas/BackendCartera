package com.cartera.empresa.service;

import com.cartera.empresa.entity.CuotaEntity;
import com.cartera.empresa.entity.FacturaEntity;
import com.cartera.empresa.repository.CuotaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class CuotaService {

    private final CuotaRepository cuotaRepository;

    public CuotaService(CuotaRepository cuotaRepository) {
        this.cuotaRepository = cuotaRepository;
    }

    public void generarCuotas(FacturaEntity factura) {
        int numeroCuotas = factura.getNumeroCuotas();
        double montoPorCuota = factura.getSaldoPendiente() / numeroCuotas;
        LocalDate fechaBase = factura.getFechaEmision();

        List<CuotaEntity> cuotas = new ArrayList<>();

        for (int i = 1; i <= numeroCuotas; i++) {
            CuotaEntity cuota = new CuotaEntity();
            cuota.setFactura(factura);
            cuota.setNumeroCuota(i);
            cuota.setMontoCuota(Math.round(montoPorCuota * 100.0) / 100.0); // redondear a 2 decimales
            cuota.setEstado("pendiente");

            // Calculamos la fecha según la frecuencia
            switch (factura.getFrecuenciaPago().toLowerCase()) {
                case "mensual":
                    cuota.setFechaCobro(fechaBase.plusMonths(i));
                    break;
                case "quincenal":
                    cuota.setFechaCobro(fechaBase.plusDays(15L * i));
                    break;
                case "semanal":
                    cuota.setFechaCobro(fechaBase.plusWeeks(i));
                    break;
                default:
                    cuota.setFechaCobro(fechaBase.plusMonths(i));
                    break;
            }

            cuotas.add(cuota);
        }

        cuotaRepository.saveAll(cuotas);
    }


    public List<CuotaEntity> listarCuotasPorFactura(Long idFactura) {
        return cuotaRepository.findByFacturaIdFactura(idFactura);
    }

    public List<CuotaEntity> listarTodasLasCuotas() {
        return cuotaRepository.findAll();
    }

}
