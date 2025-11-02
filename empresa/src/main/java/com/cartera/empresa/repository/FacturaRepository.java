package com.cartera.empresa.repository;

import com.cartera.empresa.entity.FacturaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FacturaRepository extends JpaRepository<FacturaEntity, Long> {
    List<FacturaEntity> findByCliente_IdCliente(Long idCliente);
}
