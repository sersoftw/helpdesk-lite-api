package com.portfolio.helpdesk.controller;

import com.portfolio.helpdesk.dto.ActualizarEstadoRequest;
import com.portfolio.helpdesk.dto.ActualizarPrioridadRequest;
import com.portfolio.helpdesk.dto.AsignarResponsableRequest;
import com.portfolio.helpdesk.dto.TicketRequest;
import com.portfolio.helpdesk.dto.TicketResponse;
import com.portfolio.helpdesk.model.EstadoTicket;
import com.portfolio.helpdesk.service.TicketService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
@Tag(name = "Tickets", description = "Operaciones para gestionar incidencias IT")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @GetMapping
    @Operation(summary = "Listar tickets", description = "Devuelve todos los tickets o filtra por estado si se envia el parametro estado")
    public ResponseEntity<List<TicketResponse>> listar(@RequestParam(required = false) EstadoTicket estado) {
        if (estado == null) {
            return ResponseEntity.ok(ticketService.listarTodos());
        }
        return ResponseEntity.ok(ticketService.listarPorEstado(estado));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar ticket por ID")
    public ResponseEntity<TicketResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(ticketService.buscarPorId(id));
    }

    @PostMapping
    @Operation(summary = "Crear un ticket")
    public ResponseEntity<TicketResponse> crear(@Valid @RequestBody TicketRequest request) {
        TicketResponse creado = ticketService.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @PatchMapping("/{id}/estado")
    @Operation(summary = "Actualizar el estado de un ticket")
    public ResponseEntity<TicketResponse> actualizarEstado(
            @PathVariable Long id,
            @Valid @RequestBody ActualizarEstadoRequest request) {
        return ResponseEntity.ok(ticketService.actualizarEstado(id, request.getEstado()));
    }

    @PatchMapping("/{id}/prioridad")
    @Operation(summary = "Actualizar la prioridad de un ticket")
    public ResponseEntity<TicketResponse> actualizarPrioridad(
            @PathVariable Long id,
            @Valid @RequestBody ActualizarPrioridadRequest request) {
        return ResponseEntity.ok(ticketService.actualizarPrioridad(id, request.getPrioridad()));
    }

    @PatchMapping("/{id}/responsable")
    @Operation(summary = "Asignar responsable a un ticket")
    public ResponseEntity<TicketResponse> asignarResponsable(
            @PathVariable Long id,
            @Valid @RequestBody AsignarResponsableRequest request) {
        return ResponseEntity.ok(ticketService.asignarResponsable(id, request.getResponsable()));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un ticket")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        ticketService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
