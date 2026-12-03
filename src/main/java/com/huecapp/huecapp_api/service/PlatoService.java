package com.huecapp.huecapp_api.service;

import com.huecapp.huecapp_api.dto.PlatoRequest;
import com.huecapp.huecapp_api.dto.PlatoResponse;
import com.huecapp.huecapp_api.entity.Local;
import com.huecapp.huecapp_api.entity.Plato;
import com.huecapp.huecapp_api.repository.LocalRepository;
import com.huecapp.huecapp_api.repository.PlatoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PlatoService {

    private final PlatoRepository platoRepository;
    private final LocalRepository localRepository;

    public PlatoService(PlatoRepository platoRepository, LocalRepository localRepository) {
        this.platoRepository = platoRepository;
        this.localRepository = localRepository;
    }

    @Transactional(readOnly = true)
    public List<PlatoResponse> listarPorLocal(Long localId) {
        if (!localRepository.existsById(localId)) {
            throw new RuntimeException("Local no encontrado con id: " + localId);
        }
        return platoRepository.findByLocalIdOrderByMenuDelDiaDescNombreAsc(localId)
                .stream()
                .map(PlatoResponse::fromEntity)
                .toList();
    }

    @Transactional
    public PlatoResponse crear(Long localId, PlatoRequest request) {
        Local local = localRepository.findById(localId)
                .orElseThrow(() -> new RuntimeException("Local no encontrado con id: " + localId));

        Plato plato = new Plato();
        plato.setLocal(local);
        plato.setNombre(request.getNombre().trim());
        plato.setDescripcion(request.getDescripcion());
        plato.setPrecio(request.getPrecio());
        plato.setImagen(request.getImagen());
        plato.setMenuDelDia(Boolean.TRUE.equals(request.getMenuDelDia()));
        plato.setAgotado(Boolean.TRUE.equals(request.getAgotado()));

        return PlatoResponse.fromEntity(platoRepository.save(plato));
    }

    @Transactional
    public PlatoResponse actualizar(Long localId, Long platoId, PlatoRequest request) {
        Plato plato = platoRepository.findById(platoId)
                .orElseThrow(() -> new RuntimeException("Plato no encontrado con id: " + platoId));

        if (!plato.getLocal().getId().equals(localId)) {
            throw new IllegalArgumentException("El plato no pertenece al local indicado");
        }

        plato.setNombre(request.getNombre().trim());
        plato.setDescripcion(request.getDescripcion());
        plato.setPrecio(request.getPrecio());
        plato.setImagen(request.getImagen());
        if (request.getMenuDelDia() != null) {
            plato.setMenuDelDia(request.getMenuDelDia());
        }
        if (request.getAgotado() != null) {
            plato.setAgotado(request.getAgotado());
        }

        return PlatoResponse.fromEntity(platoRepository.save(plato));
    }
}