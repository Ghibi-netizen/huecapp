package com.huecapp.huecapp_api.controller;

import com.huecapp.huecapp_api.dto.ResenaRequest;
import com.huecapp.huecapp_api.dto.ResenaResponse;
import com.huecapp.huecapp_api.dto.RespuestaResenaRequest;
import com.huecapp.huecapp_api.service.ResenaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/locales/{localId}/resenas")
@CrossOrigin(origins = "*")
public class ResenaController {

    private final ResenaService resenaService;

    public ResenaController(ResenaService resenaService) {
        this.resenaService = resenaService;
    }

    @GetMapping
    public ResponseEntity<List<ResenaResponse>> listarPorLocal(@PathVariable Long localId) {
        return ResponseEntity.ok(resenaService.listarPorLocal(localId));
    }

    @PostMapping
    public ResponseEntity<ResenaResponse> crear(
            @PathVariable Long localId,
            @Valid @RequestBody ResenaRequest request,
            Authentication authentication) {
        String correoUsuario = authentication.getName();
        ResenaResponse creada = resenaService.crear(localId, correoUsuario, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @PutMapping("/{resenaId}/respuesta")
    public ResponseEntity<ResenaResponse> responder(
            @PathVariable Long localId,
            @PathVariable Long resenaId,
            @Valid @RequestBody RespuestaResenaRequest request) {
        return ResponseEntity.ok(resenaService.responder(localId, resenaId, request));
    }
}