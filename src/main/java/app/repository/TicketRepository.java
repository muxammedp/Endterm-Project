package app.repository;

import app.model.Ticket;
import app.utils.DatabaseManager;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.*;

@Repository
public class TicketRepository {

    public List<Ticket> findAll() throws Exception {
        List<Ticket> list = new ArrayList<>();
        Connection c = DatabaseManager.getInstance().getConnection();
        ResultSet rs = c.prepareStatement("SELECT * FROM tickets").executeQuery();

        while (rs.next()) {
            Ticket t = new Ticket();
            t.setId(rs.getInt("id"));
            t.setBookingId(rs.getInt("booking_id"));
            t.setShowtimeId(rs.getInt("showtime_id"));
            t.setSeatId(rs.getInt("seat_id"));
            t.setPrice(rs.getBigDecimal("price"));
            list.add(t);
        }
        return list;
    }

    public void save(Ticket t) throws Exception {
        Connection c = DatabaseManager.getInstance().getConnection();
        PreparedStatement ps = c.prepareStatement(
                "INSERT INTO tickets(booking_id,showtime_id,seat_id,price) VALUES (?,?,?,?)");
        ps.setInt(1, t.getBookingId());
        ps.setInt(2, t.getShowtimeId());
        ps.setInt(3, t.getSeatId());
        ps.setBigDecimal(4, t.getPrice());
        ps.executeUpdate();
    }
}
