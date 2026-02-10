package app.service;

import app.repository.BookingRepository;
import app.model.Booking;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

    private final BookingRepository repo;

    public BookingService(BookingRepository repo) {
        this.repo = repo;
    }

    public List<Booking> getAll() throws Exception {
        return repo.findAll();
    }

    public void add(Booking booking) throws Exception {
        repo.save(booking);
    }
}
