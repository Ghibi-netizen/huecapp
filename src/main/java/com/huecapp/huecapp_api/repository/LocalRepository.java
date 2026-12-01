package com.huecapp.huecapp_api.repository;

import com.huecapp.huecapp_api.entity.Local;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface LocalRepository extends JpaRepository<Local, Long> {
    // Listar solo locales activos
    List<Local> findByActivoTrue();

    // Búsqueda por nombre (RF-09)
    List<Local> findByNombreContainingIgnoreCaseAndActivoTrue(String nombre);

    // Filtro por presupuesto estudiantil (RF-18)
    List<Local> findByPrecioPromedioLessThanEqualAndActivoTrue(BigDecimal presupuestoMax);
}