package com.huecapp.huecapp_api.service;

import com.huecapp.huecapp_api.dto.LocalRequest;
import com.huecapp.huecapp_api.dto.LocalResponse;
import com.huecapp.huecapp_api.entity.Local;
import com.huecapp.huecapp_api.entity.Rol;
import com.huecapp.huecapp_api.entity.Usuario;
import com.huecapp.huecapp_api.repository.LocalRepository;
import com.huecapp.huecapp_api.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
public class LocalService {

    private final LocalRepository localRepository;
    private final UsuarioRepository usuarioRepository;

    public LocalService(LocalRepository localRepository, UsuarioRepository usuarioRepository) {
        this.localRepository = localRepository;
        this.usuarioRepository = usuarioRepository;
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
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Local no encontrado con id: " + id));
        return toResponse(local);
    }

    @Transactional
    public LocalResponse crearLocal(LocalRequest request) {
        Usuario usuarioActual = obtenerUsuarioAutenticado();

        if (usuarioActual.getRol() != Rol.DUENO && usuarioActual.getRol() != Rol.ADMIN) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Solo usuarios con rol DUENO o ADMIN pueden registrar un local"
            );
        }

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
        local.setDueno(usuarioActual);

        Local guardado = localRepository.save(local);
        return toResponse(guardado);
    }

    private Usuario obtenerUsuarioAutenticado() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated() || "anonymousUser".equals(auth.getPrincipal())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Debes iniciar sesión");
        }

        String correo = auth.getName().trim().toLowerCase();
        return usuarioRepository.findByCorreo(correo)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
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
        if (local.getDueno() != null) {
            res.setDuenoId(local.getDueno().getId());
        }
        return res;
    }
}