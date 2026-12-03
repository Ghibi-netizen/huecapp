package com.huecapp.huecapp_api.dto;

import com.huecapp.huecapp_api.entity.Resena;
import java.time.LocalDateTime;

public class ResenaResponse {
    private Long id;
    private Long localId;
    private String nombreLocal;
    private Long usuarioId;
    private String nombreUsuario;
    private Integer calificacion;
    private String comentario;
    private String etiquetas;
    private String respuestaDueno;
    private LocalDateTime fechaRespuesta;
    private LocalDateTime creadoEn;

    public static ResenaResponse fromEntity(Resena resena) {
        ResenaResponse dto = new ResenaResponse();
        dto.id = resena.getId();
        dto.localId = resena.getLocal().getId();
        dto.nombreLocal = resena.getLocal().getNombre();
        dto.usuarioId = resena.getUsuario().getId();
        dto.nombreUsuario = resena.getUsuario().getNombre();
        dto.calificacion = resena.getCalificacion();
        dto.comentario = resena.getComentario();
        dto.etiquetas = resena.getEtiquetas();
        dto.respuestaDueno = resena.getRespuestaDueno();
        dto.fechaRespuesta = resena.getFechaRespuesta();
        dto.creadoEn = resena.getCreadoEn();
        return dto;
    }

    public Long getId() { return id; }
    public Long getLocalId() { return localId; }
    public String getNombreLocal() { return nombreLocal; }
    public Long getUsuarioId() { return usuarioId; }
    public String getNombreUsuario() { return nombreUsuario; }
    public Integer getCalificacion() { return calificacion; }
    public String getComentario() { return comentario; }
    public String getEtiquetas() { return etiquetas; }
    public String getRespuestaDueno() { return respuestaDueno; }
    public LocalDateTime getFechaRespuesta() { return fechaRespuesta; }
    public LocalDateTime getCreadoEn() { return creadoEn; }
}