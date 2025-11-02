package com.cartera.empresa.controller;

import com.cartera.empresa.entity.CuotaEntity;
import com.cartera.empresa.service.CuotaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cuotas")
@CrossOrigin(origins = "http://localhost:5173")
public class CuotaController {

    private final CuotaService cuotaService;

    public CuotaController(CuotaService cuotaService) {
        this.cuotaService = cuotaService;
    }

    @GetMapping("/factura/{idFactura}")
    public List<CuotaEntity> listarCuotasPorFactura(@PathVariable Long idFactura) {
        return cuotaService.listarCuotasPorFactura(idFactura);
    }

    @GetMapping
    public List<CuotaEntity> listarTodasLasCuotas() {
        return cuotaService.listarTodasLasCuotas();
    }

}
