package com.portfolio.helpdesk.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AsignarResponsableRequest {

    @NotBlank(message = "El responsable es obligatorio")
    @Size(max = 80, message = "El responsable no puede superar los 80 caracteres")
    private String responsable;

    public String getResponsable() {
        return responsable;
    }

    public void setResponsable(String responsable) {
        this.responsable = responsable;
    }
}
