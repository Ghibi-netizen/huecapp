package com.huecapp.huecapp_api.controller;

import com.huecapp.huecapp_api.dto.PlatoRequest;
import com.huecapp.huecapp_api.dto.PlatoResponse;
import com.huecapp.huecapp_api.service.PlatoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/locales/{localId}/platos")
@CrossOrigin(origins = "*")
public class PlatoController {

    private final PlatoService platoService;

    public PlatoController(PlatoService platoService) {
        this.platoService = platoService;
    }

    @GetMapping
    public ResponseEntity<List<PlatoResponse>> listarPorLocal(@PathVariable Long localId) {
        return ResponseEntity.ok(platoService.listarPorLocal(localId));
    }

    @PostMapping
    public ResponseEntity<PlatoResponse> crear(
            @PathVariable Long localId,
            @Valid @RequestBody PlatoRequest request) {
        PlatoResponse creado = platoService.crear(localId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @PutMapping("/{platoId}")
    public ResponseEntity<PlatoResponse> actualizar(
            @PathVariable Long localId,
            @PathVariable Long platoId,
            @Valid @RequestBody PlatoRequest request) {
        return ResponseEntity.ok(platoService.actualizar(localId, platoId, request));
    }
}