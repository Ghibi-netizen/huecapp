package com.huecapp.huecapp_api.dto;

import com.huecapp.huecapp_api.entity.Plato;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PlatoResponse {
    private Long id;
    private Long localId;
    private String nombreLocal;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private String imagen;
    private Boolean menuDelDia;
    private Boolean agotado;
    private LocalDateTime actualizadoEn;

    public static PlatoResponse fromEntity(Plato plato) {
        PlatoResponse dto = new PlatoResponse();
        dto.id = plato.getId();
        dto.localId = plato.getLocal().getId();
        dto.nombreLocal = plato.getLocal().getNombre();
        dto.nombre = plato.getNombre();
        dto.descripcion = plato.getDescripcion();
        dto.precio = plato.getPrecio();
        dto.imagen = plato.getImagen();
        dto.menuDelDia = plato.getMenuDelDia();
        dto.agotado = plato.getAgotado();
        dto.actualizadoEn = plato.getActualizadoEn();
        return dto;
    }

    public Long getId() { return id; }
    public Long getLocalId() { return localId; }
    public String getNombreLocal() { return nombreLocal; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public BigDecimal getPrecio() { return precio; }
    public String getImagen() { return imagen; }
    public Boolean getMenuDelDia() { return menuDelDia; }
    public Boolean getAgotado() { return agotado; }
    public LocalDateTime getActualizadoEn() { return actualizadoEn; }
}