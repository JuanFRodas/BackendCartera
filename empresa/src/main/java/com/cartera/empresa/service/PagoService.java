package com.cartera.empresa.service;

import com.cartera.empresa.entity.CuotaEntity;
import com.cartera.empresa.entity.FacturaEntity;
import com.cartera.empresa.entity.PagoEntity;
import com.cartera.empresa.repository.CuotaRepository;
import com.cartera.empresa.repository.FacturaRepository;
import com.cartera.empresa.repository.PagoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PagoService {

    private final PagoRepository pagoRepository;
    private final CuotaRepository cuotaRepository;
    private final FacturaRepository facturaRepository;

    public PagoService(PagoRepository pagoRepository,
                       CuotaRepository cuotaRepository,
                       FacturaRepository facturaRepository) {
        this.pagoRepository = pagoRepository;
        this.cuotaRepository = cuotaRepository;
        this.facturaRepository = facturaRepository;
    }

    public void pagarCuota(Long idCuota, Double montoPagado, String metodoPago) {
        CuotaEntity cuota = cuotaRepository.findById(idCuota)
                .orElseThrow(() -> new RuntimeException("La cuota no existe"));

        FacturaEntity factura = cuota.getFactura();

        // Verificamos si ya está pagada
        if ("pagada".equalsIgnoreCase(cuota.getEstado())) {
            throw new RuntimeException("La cuota ya fue pagada");
        }

        // Crear el pago
        PagoEntity pago = new PagoEntity();
        pago.setCuota(cuota);
        pago.setFechaPago(LocalDate.now());
        pago.setMontoPagado(montoPagado);
        pago.setMetodoPago(metodoPago);

        pagoRepository.save(pago);

        // Actualizar cuota
        cuota.setEstado("pagada");
        cuotaRepository.save(cuota);

        // Reducir saldo pendiente de la factura
        double nuevoSaldo = factura.getSaldoPendiente() - montoPagado;
        factura.setSaldoPendiente(Math.max(0.0, nuevoSaldo));

        // Si todas las cuotas están pagadas, se marca la factura completa
        List<CuotaEntity> cuotasFactura = cuotaRepository.findByFacturaIdFactura(factura.getIdFactura());
        boolean todasPagadas = cuotasFactura.stream()
                .allMatch(c -> "pagada".equalsIgnoreCase(c.getEstado()));

        if (todasPagadas) {
            factura.setEstado("pagada");
        }

        facturaRepository.save(factura);
    }
}
