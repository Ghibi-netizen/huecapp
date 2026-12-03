package com.huecapp.huecapp_api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RespuestaResenaRequest {

    @NotBlank(message = "La respuesta no puede estar vacía")
    @Size(max = 1000, message = "La respuesta no puede superar los 1000 caracteres")
    private String respuesta;

    public String getRespuesta() { return respuesta; }
    public void setRespuesta(String respuesta) { this.respuesta = respuesta; }
}