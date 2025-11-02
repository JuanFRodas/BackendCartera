package com.cartera.empresa.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "cuota")
public class CuotaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cuota")
    private Long idCuota;

    @ManyToOne
    @JoinColumn(name = "id_factura")
    private FacturaEntity factura;

    @Column(name = "numero_cuota")
    private int numeroCuota;

    @Column(name = "fecha_cobro")
    private LocalDate fechaCobro;

    @Column(name = "monto_cuota")
    private Double montoCuota;

    @Column(name = "estado")
    private String estado;

    public CuotaEntity() {}

    // Getters y setters
    public Long getIdCuota() {
        return idCuota;
    }

    public void setIdCuota(Long idCuota) {
        this.idCuota = idCuota;
    }

    public FacturaEntity getFactura() {
        return factura;
    }

    public void setFactura(FacturaEntity factura) {
        this.factura = factura;
    }

    public int getNumeroCuota() {
        return numeroCuota;
    }

    public void setNumeroCuota(int numeroCuota) {
        this.numeroCuota = numeroCuota;
    }

    public LocalDate getFechaCobro() {
        return fechaCobro;
    }

    public void setFechaCobro(LocalDate fechaCobro) {
        this.fechaCobro = fechaCobro;
    }

    public Double getMontoCuota() {
        return montoCuota;
    }

    public void setMontoCuota(Double montoCuota) {
        this.montoCuota = montoCuota;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
