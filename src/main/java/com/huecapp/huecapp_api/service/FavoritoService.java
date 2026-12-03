package com.huecapp.huecapp_api.service;

import com.huecapp.huecapp_api.dto.FavoritoResponse;
import com.huecapp.huecapp_api.entity.Favorito;
import com.huecapp.huecapp_api.entity.Local;
import com.huecapp.huecapp_api.entity.Usuario;
import com.huecapp.huecapp_api.repository.FavoritoRepository;
import com.huecapp.huecapp_api.repository.LocalRepository;
import com.huecapp.huecapp_api.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class FavoritoService {

    private final FavoritoRepository favoritoRepository;
    private final UsuarioRepository usuarioRepository;
    private final LocalRepository localRepository;

    public FavoritoService(
            FavoritoRepository favoritoRepository,
            UsuarioRepository usuarioRepository,
            LocalRepository localRepository) {
        this.favoritoRepository = favoritoRepository;
        this.usuarioRepository = usuarioRepository;
        this.localRepository = localRepository;
    }

    @Transactional(readOnly = true)
    public List<FavoritoResponse> listarMisFavoritos(String correoUsuario) {
        Usuario usuario = usuarioRepository.findByCorreo(correoUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado: " + correoUsuario));

        return favoritoRepository.findByUsuarioIdOrderByCreadoEnDesc(usuario.getId())
                .stream()
                .map(FavoritoResponse::fromEntity)
                .toList();
    }

    @Transactional
    public FavoritoResponse agregar(String correoUsuario, Long localId) {
        Usuario usuario = usuarioRepository.findByCorreo(correoUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado: " + correoUsuario));

        Local local = localRepository.findById(localId)
                .orElseThrow(() -> new RuntimeException("Local no encontrado con id: " + localId));

        return favoritoRepository.findByUsuarioIdAndLocalId(usuario.getId(), local.getId())
                .map(FavoritoResponse::fromEntity)
                .orElseGet(() -> {
                    Favorito favorito = new Favorito();
                    favorito.setUsuario(usuario);
                    favorito.setLocal(local);
                    return FavoritoResponse.fromEntity(favoritoRepository.save(favorito));
                });
    }

    @Transactional
    public void quitar(String correoUsuario, Long localId) {
        Usuario usuario = usuarioRepository.findByCorreo(correoUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado: " + correoUsuario));

        Favorito favorito = favoritoRepository.findByUsuarioIdAndLocalId(usuario.getId(), localId)
                .orElseThrow(() -> new RuntimeException("El local no está en favoritos"));

        favoritoRepository.delete(favorito);
    }
}