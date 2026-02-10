package app.controller;

import app.service.SeatService;
import app.model.Seat;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/seats")
public class SeatController {
    private final SeatService service;
    public SeatController(SeatService s){this.service=s;}

    @GetMapping
    public List<Seat> all() throws Exception {
        return service.getAll();
    }

    @PostMapping
    public void add(@RequestBody Seat s) throws Exception {
        service.add(s);
    }
}
