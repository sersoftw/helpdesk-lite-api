package com.portfolio.helpdesk.dto;

import com.portfolio.helpdesk.model.EstadoTicket;
import com.portfolio.helpdesk.model.PrioridadTicket;

import java.time.LocalDateTime;

public class TicketResponse {

    private Long id;
    private String titulo;
    private String descripcion;
    private EstadoTicket estado;
    private PrioridadTicket prioridad;
    private String responsable;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaCierre;

    public TicketResponse(Long id, String titulo, String descripcion, EstadoTicket estado,
                          PrioridadTicket prioridad, String responsable,
                          LocalDateTime fechaCreacion, LocalDateTime fechaCierre) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.estado = estado;
        this.prioridad = prioridad;
        this.responsable = responsable;
        this.fechaCreacion = fechaCreacion;
        this.fechaCierre = fechaCierre;
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public EstadoTicket getEstado() {
        return estado;
    }

    public PrioridadTicket getPrioridad() {
        return prioridad;
    }

    public String getResponsable() {
        return responsable;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public LocalDateTime getFechaCierre() {
        return fechaCierre;
    }
}
