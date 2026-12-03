package com.huecapp.huecapp_api.repository;

import com.huecapp.huecapp_api.entity.Plato;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlatoRepository extends JpaRepository<Plato, Long> {
    List<Plato> findByLocalIdOrderByMenuDelDiaDescNombreAsc(Long localId);
}