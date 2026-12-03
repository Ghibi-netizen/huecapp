package com.huecapp.huecapp_api.service;

import com.huecapp.huecapp_api.dto.ResenaRequest;
import com.huecapp.huecapp_api.dto.ResenaResponse;
import com.huecapp.huecapp_api.dto.RespuestaResenaRequest;
import com.huecapp.huecapp_api.entity.Local;
import com.huecapp.huecapp_api.entity.Resena;
import com.huecapp.huecapp_api.entity.Usuario;
import com.huecapp.huecapp_api.repository.LocalRepository;
import com.huecapp.huecapp_api.repository.ResenaRepository;
import com.huecapp.huecapp_api.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ResenaService {

    private final ResenaRepository resenaRepository;
    private final LocalRepository localRepository;
    private final UsuarioRepository usuarioRepository;

    public ResenaService(
            ResenaRepository resenaRepository,
            LocalRepository localRepository,
            UsuarioRepository usuarioRepository) {
        this.resenaRepository = resenaRepository;
        this.localRepository = localRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional(readOnly = true)
    public List<ResenaResponse> listarPorLocal(Long localId) {
        if (!localRepository.existsById(localId)) {
            throw new RuntimeException("Local no encontrado con id: " + localId);
        }
        return resenaRepository.findByLocalIdOrderByCreadoEnDesc(localId)
                .stream()
                .map(ResenaResponse::fromEntity)
                .toList();
    }

    @Transactional
    public ResenaResponse crear(Long localId, String correoUsuario, ResenaRequest request) {
        Local local = localRepository.findById(localId)
                .orElseThrow(() -> new RuntimeException("Local no encontrado con id: " + localId));

        Usuario usuario = usuarioRepository.findByCorreo(correoUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado: " + correoUsuario));

        Resena resena = new Resena();
        resena.setLocal(local);
        resena.setUsuario(usuario);
        resena.setCalificacion(request.getCalificacion());
        resena.setComentario(request.getComentario());
        resena.setEtiquetas(request.getEtiquetas());

        Resena guardada = resenaRepository.save(resena);
        recalcularPromedioLocal(local);

        return ResenaResponse.fromEntity(guardada);
    }

    @Transactional
    public ResenaResponse responder(Long localId, Long resenaId, RespuestaResenaRequest request) {
        Resena resena = resenaRepository.findById(resenaId)
                .orElseThrow(() -> new RuntimeException("Reseña no encontrada con id: " + resenaId));

        if (!resena.getLocal().getId().equals(localId)) {
            throw new IllegalArgumentException("La reseña no pertenece al local indicado");
        }

        resena.setRespuestaDueno(request.getRespuesta().trim());
        resena.setFechaRespuesta(LocalDateTime.now());

        return ResenaResponse.fromEntity(resenaRepository.save(resena));
    }

    private void recalcularPromedioLocal(Local local) {
        List<Resena> resenas = resenaRepository.findByLocalIdOrderByCreadoEnDesc(local.getId());
        if (resenas.isEmpty()) {
            local.setCalificacionPromedio(0.0);
        } else {
            double promedio = resenas.stream()
                    .mapToInt(Resena::getCalificacion)
                    .average()
                    .orElse(0.0);
            double redondeado = Math.round(promedio * 10.0) / 10.0;
            local.setCalificacionPromedio(redondeado);
        }
        localRepository.save(local);
    }
}