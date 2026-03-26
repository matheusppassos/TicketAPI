package br.com.minhaempresa.tickets.controller;

import br.com.minhaempresa.tickets.domain.Ticket;
import br.com.minhaempresa.tickets.dto.StatusUpdateDTO;
import br.com.minhaempresa.tickets.dto.TicketUpdateDTO;
import br.com.minhaempresa.tickets.service.TicketService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketService service;

    public TicketController(TicketService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Ticket> criar(@RequestBody Ticket ticket) {
        Ticket novoTicket = service.criar(ticket);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoTicket);
    }

    @GetMapping
    public ResponseEntity<List<Ticket>> listar() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ticket> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Ticket> atualizarCampos(
            @PathVariable Long id, 
            @RequestBody TicketUpdateDTO dto) {
        Ticket atualizado = service.atualizarCampos(id, dto.titulo(), dto.descricao());
        return ResponseEntity.ok(atualizado);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Ticket> atualizarStatus(
            @PathVariable Long id, 
            @RequestBody StatusUpdateDTO dto) {
        Ticket atualizado = service.atualizarStatus(id, dto.status());
        return ResponseEntity.ok(atualizado);
    }
}