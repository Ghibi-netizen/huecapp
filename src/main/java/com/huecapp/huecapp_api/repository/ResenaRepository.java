package com.huecapp.huecapp_api.repository;

import com.huecapp.huecapp_api.entity.Resena;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResenaRepository extends JpaRepository<Resena, Long> {
    List<Resena> findByLocalIdOrderByCreadoEnDesc(Long localId);
}