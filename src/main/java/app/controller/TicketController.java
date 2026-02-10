package app.controller;

import app.service.TicketService;
import app.model.Ticket;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    private final TicketService service;

    public TicketController(TicketService service) {
        this.service = service;
    }

    @GetMapping
    public List<Ticket> getAll() throws Exception {
        return service.getAll();
    }

    @PostMapping
    public void add(@RequestBody Ticket ticket) throws Exception {
        service.add(ticket);
    }
}
