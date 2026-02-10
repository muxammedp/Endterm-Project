package app.repository;

import app.model.Booking;
import app.utils.DatabaseManager;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.*;

@Repository
public class BookingRepository {

    public List<Booking> findAll() throws Exception {
        List<Booking> list = new ArrayList<>();
        Connection c = DatabaseManager.getInstance().getConnection();
        ResultSet rs = c.prepareStatement("SELECT * FROM bookings").executeQuery();

        while (rs.next()) {
            Booking b = new Booking();
            b.setId(rs.getInt("id"));
            b.setCustomerName(rs.getString("customer_name"));
            b.setCreatedAt(rs.getTimestamp("created_at"));
            list.add(b);
        }
        return list;
    }

    public void save(Booking b) throws Exception {
        Connection c = DatabaseManager.getInstance().getConnection();
        PreparedStatement ps = c.prepareStatement(
                "INSERT INTO bookings(customer_name) VALUES (?)");
        ps.setString(1, b.getCustomerName());
        ps.executeUpdate();
    }
}
