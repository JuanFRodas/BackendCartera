package com.cartera.empresa.controller;

import com.cartera.empresa.service.PagoService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/pagos")
@CrossOrigin(origins = "http://localhost:5173")
public class PagoController {

    private final PagoService pagoService;

    public PagoController(PagoService pagoService) {
        this.pagoService = pagoService;
    }

    @PostMapping("/pagar/{idCuota}")
    public ResponseEntity<Map<String, String>> pagarCuota(
            @PathVariable Long idCuota,
            @RequestParam Double monto,
            @RequestParam String metodoPago) {

        pagoService.pagarCuota(idCuota, monto, metodoPago);

        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("mensaje", "Pago registrado correctamente");

        return ResponseEntity.ok(respuesta);
    }
}

