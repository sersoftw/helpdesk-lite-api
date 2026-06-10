package com.portfolio.helpdesk.dto;

import com.portfolio.helpdesk.model.EstadoTicket;
import jakarta.validation.constraints.NotNull;

public class ActualizarEstadoRequest {

    @NotNull(message = "El estado es obligatorio")
    private EstadoTicket estado;

    public EstadoTicket getEstado() {
        return estado;
    }

    public void setEstado(EstadoTicket estado) {
        this.estado = estado;
    }
}
