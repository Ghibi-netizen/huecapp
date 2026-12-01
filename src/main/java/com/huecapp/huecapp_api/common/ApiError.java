package com.huecapp.huecapp_api.common;

import java.time.LocalDateTime;

public class ApiError {
    private int status;
    private String mensaje;
    private LocalDateTime timestamp = LocalDateTime.now();

    public ApiError(int status, String mensaje) {
        this.status = status;
        this.mensaje = mensaje;
    }

    public int getStatus() { return status; }
    public String getMensaje() { return mensaje; }
    public LocalDateTime getTimestamp() { return timestamp; }
}