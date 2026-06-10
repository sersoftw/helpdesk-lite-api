package com.portfolio.helpdesk.exception;

import java.time.LocalDateTime;
import java.util.List;

public class ApiError {

    private LocalDateTime fecha;
    private int estadoHttp;
    private String mensaje;
    private List<String> errores;

    public ApiError(int estadoHttp, String mensaje, List<String> errores) {
        this.fecha = LocalDateTime.now();
        this.estadoHttp = estadoHttp;
        this.mensaje = mensaje;
        this.errores = errores;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public int getEstadoHttp() {
        return estadoHttp;
    }

    public String getMensaje() {
        return mensaje;
    }

    public List<String> getErrores() {
        return errores;
    }
}
