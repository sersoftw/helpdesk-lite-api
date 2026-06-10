package com.portfolio.helpdesk.config;

import com.portfolio.helpdesk.model.EstadoTicket;
import com.portfolio.helpdesk.model.PrioridadTicket;
import com.portfolio.helpdesk.model.Ticket;
import com.portfolio.helpdesk.repository.TicketRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner cargarDatosIniciales(TicketRepository ticketRepository) {
        return args -> {
            if (ticketRepository.count() == 0) {
                ticketRepository.save(new Ticket(
                        "Error al iniciar sesion",
                        "El usuario indica que no puede acceder con sus credenciales corporativas.",
                        EstadoTicket.ABIERTO,
                        PrioridadTicket.ALTA,
                        "Soporte Nivel 1"
                ));

                ticketRepository.save(new Ticket(
                        "Problema de conexion con base de datos",
                        "La aplicacion muestra errores intermitentes al consultar clientes.",
                        EstadoTicket.EN_PROCESO,
                        PrioridadTicket.ALTA,
                        "Equipo Backend"
                ));

                ticketRepository.save(new Ticket(
                        "Pantalla en blanco al cargar clientes",
                        "Algunos usuarios ven una pantalla vacia al abrir el modulo de clientes.",
                        EstadoTicket.ABIERTO,
                        PrioridadTicket.MEDIA,
                        "Frontend"
                ));

                ticketRepository.save(new Ticket(
                        "Lentitud en generacion de informes",
                        "Los informes mensuales tardan mas de lo esperado en generarse.",
                        EstadoTicket.EN_PROCESO,
                        PrioridadTicket.MEDIA,
                        "Equipo Datos"
                ));

                ticketRepository.save(new Ticket(
                        "Fallo al exportar PDF",
                        "El boton de exportacion a PDF no genera el documento correctamente.",
                        EstadoTicket.RESUELTO,
                        PrioridadTicket.BAJA,
                        "Soporte Nivel 2"
                ));
            }
        };
    }
}
