package com.huecapp.huecapp_api.repository;

import com.huecapp.huecapp_api.entity.Favorito;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FavoritoRepository extends JpaRepository<Favorito, Long> {
    List<Favorito> findByUsuarioIdOrderByCreadoEnDesc(Long usuarioId);
    Optional<Favorito> findByUsuarioIdAndLocalId(Long usuarioId, Long localId);
    boolean existsByUsuarioIdAndLocalId(Long usuarioId, Long localId);
}