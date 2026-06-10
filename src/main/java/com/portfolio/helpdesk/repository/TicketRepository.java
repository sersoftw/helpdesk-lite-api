package com.portfolio.helpdesk.repository;

import com.portfolio.helpdesk.model.EstadoTicket;
import com.portfolio.helpdesk.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    List<Ticket> findByEstado(EstadoTicket estado);
}
