package app.controller;

import app.service.ShowtimeService;
import app.model.Showtime;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/showtimes")
public class ShowtimeController {

    private final ShowtimeService service;

    public ShowtimeController(ShowtimeService service) {
        this.service = service;
    }

    @GetMapping
    public List<Showtime> getAll() throws Exception {
        return service.getAll();
    }

    @PostMapping
    public void add(@RequestBody Showtime showtime) throws Exception {
        service.add(showtime);
    }
}
