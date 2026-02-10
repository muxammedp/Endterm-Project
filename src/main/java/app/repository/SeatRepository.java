package app.repository;

import app.model.Seat;
import app.utils.DatabaseManager;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.*;

@Repository
public class SeatRepository {

    public List<Seat> findAll() throws Exception {
        List<Seat> list = new ArrayList<>();
        Connection c = DatabaseManager.getInstance().getConnection();
        ResultSet rs = c.prepareStatement("SELECT * FROM seats").executeQuery();

        while (rs.next()) {
            Seat s = new Seat();
            s.setId(rs.getInt("id"));
            s.setHallNumber(rs.getInt("hall_number"));
            s.setSeatRow(rs.getInt("seat_row"));
            s.setSeatNumber(rs.getInt("seat_number"));
            list.add(s);
        }
        return list;
    }

    public void save(Seat s) throws Exception {
        Connection c = DatabaseManager.getInstance().getConnection();
        PreparedStatement ps = c.prepareStatement(
                "INSERT INTO seats(hall_number,seat_row,seat_number) VALUES (?,?,?)");
        ps.setInt(1, s.getHallNumber());
        ps.setInt(2, s.getSeatRow());
        ps.setInt(3, s.getSeatNumber());
        ps.executeUpdate();
    }
}
