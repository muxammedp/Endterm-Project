package app.service;

import app.repository.TicketRepository;
import app.model.Ticket;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketService {

    private final TicketRepository repo;

    public TicketService(TicketRepository repo) {
        this.repo = repo;
    }

    public List<Ticket> getAll() throws Exception {
        return repo.findAll();
    }

    public void add(Ticket ticket) throws Exception {
        repo.save(ticket);
    }
}
