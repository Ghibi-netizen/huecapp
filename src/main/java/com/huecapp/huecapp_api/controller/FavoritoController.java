package com.huecapp.huecapp_api.controller;

import com.huecapp.huecapp_api.dto.FavoritoResponse;
import com.huecapp.huecapp_api.service.FavoritoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/favoritos")
@CrossOrigin(origins = "*")
public class FavoritoController {

    private final FavoritoService favoritoService;

    public FavoritoController(FavoritoService favoritoService) {
        this.favoritoService = favoritoService;
    }

    @GetMapping
    public ResponseEntity<List<FavoritoResponse>> listarMisFavoritos(Authentication authentication) {
        return ResponseEntity.ok(favoritoService.listarMisFavoritos(authentication.getName()));
    }

    @PostMapping("/{localId}")
    public ResponseEntity<FavoritoResponse> agregar(
            @PathVariable Long localId,
            Authentication authentication) {
        FavoritoResponse creado = favoritoService.agregar(authentication.getName(), localId);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @DeleteMapping("/{localId}")
    public ResponseEntity<Void> quitar(
            @PathVariable Long localId,
            Authentication authentication) {
        favoritoService.quitar(authentication.getName(), localId);
        return ResponseEntity.noContent().build();
    }
}