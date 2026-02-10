package app.service;

import app.repository.MovieRepository;
import app.model.Movie;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MovieService {
    private final MovieRepository repo;
    public MovieService(MovieRepository r){this.repo=r;}

    public List<Movie> getAll() throws Exception {
        return repo.findAll();
    }

    public void add(Movie m) throws Exception {
        repo.save(m);
    }
}
