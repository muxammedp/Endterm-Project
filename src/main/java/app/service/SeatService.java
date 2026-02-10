package app.service;

import app.repository.SeatRepository;
import app.model.Seat;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SeatService {
    private final SeatRepository repo;
    public SeatService(SeatRepository r){this.repo=r;}

    public List<Seat> getAll() throws Exception {
        return repo.findAll();
    }

    public void add(Seat s) throws Exception {
        repo.save(s);
    }
}
