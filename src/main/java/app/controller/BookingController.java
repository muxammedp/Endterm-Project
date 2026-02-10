package app.controller;

import app.service.BookingService;
import app.model.Booking;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    @GetMapping
    public List<Booking> getAll() throws Exception {
        return service.getAll();
    }

    @PostMapping
    public void add(@RequestBody Booking booking) throws Exception {
        service.add(booking);
    }
}
