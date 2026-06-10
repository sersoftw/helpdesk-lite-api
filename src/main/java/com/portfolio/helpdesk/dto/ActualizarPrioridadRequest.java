package com.portfolio.helpdesk.dto;

import com.portfolio.helpdesk.model.PrioridadTicket;
import jakarta.validation.constraints.NotNull;

public class ActualizarPrioridadRequest {

    @NotNull(message = "La prioridad es obligatoria")
    private PrioridadTicket prioridad;

    public PrioridadTicket getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(PrioridadTicket prioridad) {
        this.prioridad = prioridad;
    }
}
