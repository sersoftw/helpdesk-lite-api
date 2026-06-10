package com.portfolio.helpdesk.service;

import com.portfolio.helpdesk.dto.TicketRequest;
import com.portfolio.helpdesk.dto.TicketResponse;
import com.portfolio.helpdesk.exception.RecursoNoEncontradoException;
import com.portfolio.helpdesk.model.EstadoTicket;
import com.portfolio.helpdesk.model.PrioridadTicket;
import com.portfolio.helpdesk.model.Ticket;
import com.portfolio.helpdesk.repository.TicketRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    @Transactional(readOnly = true)
    public List<TicketResponse> listarTodos() {
        return ticketRepository.findAll()
                .stream()
                .map(this::convertirAResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<TicketResponse> listarPorEstado(EstadoTicket estado) {
        return ticketRepository.findByEstado(estado)
                .stream()
                .map(this::convertirAResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public TicketResponse buscarPorId(Long id) {
        Ticket ticket = obtenerTicket(id);
        return convertirAResponse(ticket);
    }

    @Transactional
    public TicketResponse crear(TicketRequest request) {
        Ticket ticket = new Ticket();
        ticket.setTitulo(request.getTitulo());
        ticket.setDescripcion(request.getDescripcion());
        ticket.setPrioridad(request.getPrioridad());
        ticket.setResponsable(request.getResponsable());
        ticket.setEstado(EstadoTicket.ABIERTO);
        ticket.setFechaCreacion(LocalDateTime.now());

        Ticket guardado = ticketRepository.save(ticket);
        return convertirAResponse(guardado);
    }

    @Transactional
    public TicketResponse actualizarEstado(Long id, EstadoTicket nuevoEstado) {
        Ticket ticket = obtenerTicket(id);
        ticket.setEstado(nuevoEstado);

        if (nuevoEstado == EstadoTicket.RESUELTO) {
            ticket.setFechaCierre(LocalDateTime.now());
        } else {
            ticket.setFechaCierre(null);
        }

        return convertirAResponse(ticket);
    }

    @Transactional
    public TicketResponse actualizarPrioridad(Long id, PrioridadTicket nuevaPrioridad) {
        Ticket ticket = obtenerTicket(id);
        ticket.setPrioridad(nuevaPrioridad);
        return convertirAResponse(ticket);
    }

    @Transactional
    public TicketResponse asignarResponsable(Long id, String responsable) {
        Ticket ticket = obtenerTicket(id);
        ticket.setResponsable(responsable);
        return convertirAResponse(ticket);
    }

    @Transactional
    public void eliminar(Long id) {
        Ticket ticket = obtenerTicket(id);
        ticketRepository.delete(ticket);
    }

    private Ticket obtenerTicket(Long id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe ningun ticket con id " + id));
    }

    private TicketResponse convertirAResponse(Ticket ticket) {
        return new TicketResponse(
                ticket.getId(),
                ticket.getTitulo(),
                ticket.getDescripcion(),
                ticket.getEstado(),
                ticket.getPrioridad(),
                ticket.getResponsable(),
                ticket.getFechaCreacion(),
                ticket.getFechaCierre()
        );
    }
}
