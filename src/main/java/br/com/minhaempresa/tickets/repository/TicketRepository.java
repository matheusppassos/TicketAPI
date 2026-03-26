package br.com.minhaempresa.tickets.repository;

import br.com.minhaempresa.tickets.domain.Ticket; 
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    
}
