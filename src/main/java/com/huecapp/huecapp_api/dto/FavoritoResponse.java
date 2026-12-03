package com.huecapp.huecapp_api.dto;

import com.huecapp.huecapp_api.entity.Favorito;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class FavoritoResponse {
    private Long id;
    private Long localId;
    private String nombreLocal;
    private String direccion;
    private BigDecimal precioPromedio;
    private Double calificacionPromedio;
    private LocalDateTime creadoEn;

    public static FavoritoResponse fromEntity(Favorito favorito) {
        FavoritoResponse dto = new FavoritoResponse();
        dto.id = favorito.getId();
        dto.localId = favorito.getLocal().getId();
        dto.nombreLocal = favorito.getLocal().getNombre();
        dto.direccion = favorito.getLocal().getDireccion();
        dto.precioPromedio = favorito.getLocal().getPrecioPromedio();
        dto.calificacionPromedio = favorito.getLocal().getCalificacionPromedio();
        dto.creadoEn = favorito.getCreadoEn();
        return dto;
    }

    public Long getId() { return id; }
    public Long getLocalId() { return localId; }
    public String getNombreLocal() { return nombreLocal; }
    public String getDireccion() { return direccion; }
    public BigDecimal getPrecioPromedio() { return precioPromedio; }
    public Double getCalificacionPromedio() { return calificacionPromedio; }
    public LocalDateTime getCreadoEn() { return creadoEn; }
}