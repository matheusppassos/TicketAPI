package br.com.minhaempresa.tickets.service;

import br.com.minhaempresa.tickets.domain.Status;
import br.com.minhaempresa.tickets.domain.Ticket;
import br.com.minhaempresa.tickets.repository.TicketRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class TicketService {

    private final TicketRepository repository;

    public TicketService(TicketRepository repository) {
        this.repository = repository;
    }

    public Ticket criar(Ticket ticket) {
        return repository.save(ticket);
    }

    public List<Ticket> listarTodos() {
        return repository.findAll();
    }

    public Ticket buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ticket não encontrado!"));
    }

    public Ticket atualizarCampos(Long id, String titulo, String descricao) {
        Ticket ticket = buscarPorId(id);
        if (titulo != null) ticket.setTitulo(titulo);
        if (descricao != null) ticket.setDescricao(descricao);
        return repository.save(ticket);
    }

    public Ticket atualizarStatus(Long id, Status novoStatus) {
        Ticket ticket = buscarPorId(id);
        
        validarTransicaoStatus(ticket.getStatus(), novoStatus);
        
        ticket.setStatus(novoStatus);
        return repository.save(ticket);
    }

    private void validarTransicaoStatus(Status atual, Status novo) {
        if (atual == novo) return;

        boolean transicaoValida = false;

        switch (atual) {
            case ABERTO:
                if (novo == Status.EM_PROGRESSO) transicaoValida = true;
                break;
            case EM_PROGRESSO:
                if (novo == Status.RESOLVIDO) transicaoValida = true;
                break;
            case RESOLVIDO:
                if (novo == Status.FECHADO) transicaoValida = true;
                break;
            case FECHADO:
                break;
        }

        if (!transicaoValida) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Transição inválida! Não é permitido mudar o status de " + atual + " para " + novo + "."
            );
        }
    }
}