package com.huecapp.huecapp_api.controller;

import com.huecapp.huecapp_api.dto.LocalRequest;
import com.huecapp.huecapp_api.dto.LocalResponse;
import com.huecapp.huecapp_api.service.LocalService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/locales")
@CrossOrigin(origins = "*")
public class LocalController {

    private final LocalService localService;

    public LocalController(LocalService localService) {
        this.localService = localService;
    }

    @GetMapping
    public ResponseEntity<List<LocalResponse>> listar(
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) BigDecimal presupuestoMax) {
        return ResponseEntity.ok(localService.listarLocales(nombre, presupuestoMax));
    }

    @GetMapping("/{id}")
    public ResponseEntity<LocalResponse> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(localService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<LocalResponse> crear(@Valid @RequestBody LocalRequest request) {
        LocalResponse creado = localService.crearLocal(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }
}