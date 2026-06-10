package com.portfolio.helpdesk.service;

import com.portfolio.helpdesk.dto.TicketRequest;
import com.portfolio.helpdesk.dto.TicketResponse;
import com.portfolio.helpdesk.exception.RecursoNoEncontradoException;
import com.portfolio.helpdesk.model.EstadoTicket;
import com.portfolio.helpdesk.model.PrioridadTicket;
import com.portfolio.helpdesk.model.Ticket;
import com.portfolio.helpdesk.repository.TicketRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TicketServiceTest {

    @Mock
    private TicketRepository ticketRepository;

    private TicketService ticketService;

    @BeforeEach
    void setUp() {
        ticketService = new TicketService(ticketRepository);
    }

    @Test
    void crear_debeGenerarTicketAbierto() {
        TicketRequest request = new TicketRequest();
        request.setTitulo("Error al iniciar sesion");
        request.setDescripcion("El usuario no puede entrar en la aplicacion.");
        request.setPrioridad(PrioridadTicket.ALTA);
        request.setResponsable("Soporte Nivel 1");

        when(ticketRepository.save(any(Ticket.class))).thenAnswer(invocation -> {
            Ticket ticket = invocation.getArgument(0);
            ticket.setId(1L);
            return ticket;
        });

        TicketResponse response = ticketService.crear(request);

        assertEquals(1L, response.getId());
        assertEquals(EstadoTicket.ABIERTO, response.getEstado());
        assertEquals(PrioridadTicket.ALTA, response.getPrioridad());
        assertEquals("Soporte Nivel 1", response.getResponsable());
    }

    @Test
    void actualizarEstado_aResuelto_debeAsignarFechaCierre() {
        Ticket ticket = new Ticket(
                "Fallo al exportar PDF",
                "No se genera el documento PDF.",
                EstadoTicket.EN_PROCESO,
                PrioridadTicket.MEDIA,
                "Soporte Nivel 2"
        );
        ticket.setId(2L);

        when(ticketRepository.findById(2L)).thenReturn(Optional.of(ticket));

        TicketResponse response = ticketService.actualizarEstado(2L, EstadoTicket.RESUELTO);

        assertEquals(EstadoTicket.RESUELTO, response.getEstado());
        assertNotNull(response.getFechaCierre());
    }

    @Test
    void buscarPorId_siNoExiste_debeLanzarExcepcion() {
        when(ticketRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RecursoNoEncontradoException.class, () -> ticketService.buscarPorId(99L));
    }
}
