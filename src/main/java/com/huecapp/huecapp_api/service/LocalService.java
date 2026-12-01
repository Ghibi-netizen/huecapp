package com.huecapp.huecapp_api.service;

import com.huecapp.huecapp_api.dto.LocalRequest;
import com.huecapp.huecapp_api.dto.LocalResponse;
import com.huecapp.huecapp_api.entity.Local;
import com.huecapp.huecapp_api.repository.LocalRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class LocalService {

    private final LocalRepository localRepository;

    public LocalService(LocalRepository localRepository) {
        this.localRepository = localRepository;
    }

    @Transactional(readOnly = true)
    public List<LocalResponse> listarLocales(String nombre, BigDecimal presupuestoMax) {
        List<Local> locales;

        if (nombre != null && !nombre.isBlank()) {
            locales = localRepository.findByNombreContainingIgnoreCaseAndActivoTrue(nombre.trim());
        } else if (presupuestoMax != null) {
            locales = localRepository.findByPrecioPromedioLessThanEqualAndActivoTrue(presupuestoMax);
        } else {
            locales = localRepository.findByActivoTrue();
        }

        return locales.stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public LocalResponse obtenerPorId(Long id) {
        Local local = localRepository.findById(id)
                .filter(Local::getActivo)
                .orElseThrow(() -> new RuntimeException("Local no encontrado con id: " + id));
        return toResponse(local);
    }

    @Transactional
    public LocalResponse crearLocal(LocalRequest request) {
        Local local = new Local();
        local.setNombre(request.getNombre());
        local.setDescripcion(request.getDescripcion());
        local.setDireccion(request.getDireccion());
        local.setReferencia(request.getReferencia());
        local.setTelefono(request.getTelefono());
        local.setPrecioPromedio(request.getPrecioPromedio());
        local.setLatitud(request.getLatitud());
        local.setLongitud(request.getLongitud());
        if (request.getEstadoActual() != null && !request.getEstadoActual().isBlank()) {
            local.setEstadoActual(request.getEstadoActual());
        }

        Local guardado = localRepository.save(local);
        return toResponse(guardado);
    }

    private LocalResponse toResponse(Local local) {
        LocalResponse res = new LocalResponse();
        res.setId(local.getId());
        res.setNombre(local.getNombre());
        res.setDescripcion(local.getDescripcion());
        res.setDireccion(local.getDireccion());
        res.setReferencia(local.getReferencia());
        res.setTelefono(local.getTelefono());
        res.setPrecioPromedio(local.getPrecioPromedio());
        res.setLatitud(local.getLatitud());
        res.setLongitud(local.getLongitud());
        res.setEstadoActual(local.getEstadoActual());
        res.setCalificacionPromedio(local.getCalificacionPromedio());
        return res;
    }
}