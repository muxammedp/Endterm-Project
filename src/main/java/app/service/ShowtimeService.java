package app.service;

import app.repository.ShowtimeRepository;
import app.model.Showtime;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShowtimeService {

    private final ShowtimeRepository repo;

    public ShowtimeService(ShowtimeRepository repo) {
        this.repo = repo;
    }

    public List<Showtime> getAll() throws Exception {
        return repo.findAll();
    }

    public void add(Showtime showtime) throws Exception {
        repo.save(showtime);
    }
}
