package com.cartera.empresa.repository;

import com.cartera.empresa.entity.CuotaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CuotaRepository extends JpaRepository<CuotaEntity, Long> {
    List<CuotaEntity> findByFacturaIdFactura(Long idFactura);
}
