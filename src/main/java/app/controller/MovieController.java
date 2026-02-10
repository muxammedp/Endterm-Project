package app.controller;

import app.service.MovieService;
import app.model.Movie;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {
    private final MovieService service;
    public MovieController(MovieService s){this.service=s;}

    @GetMapping
    public List<Movie> all() throws Exception {
        return service.getAll();
    }

    @PostMapping
    public void add(@RequestBody Movie m) throws Exception {
        service.add(m);
    }
}
