package app.repository;

import app.model.Showtime;
import app.utils.DatabaseManager;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.*;

@Repository
public class ShowtimeRepository {

    public List<Showtime> findAll() throws Exception {
        List<Showtime> list = new ArrayList<>();
        Connection c = DatabaseManager.getInstance().getConnection();
        ResultSet rs = c.prepareStatement("SELECT * FROM showtimes").executeQuery();

        while (rs.next()) {
            Showtime s = new Showtime();
            s.setId(rs.getInt("id"));
            s.setMovieId(rs.getInt("movie_id"));
            s.setStartTime(rs.getTimestamp("start_time"));
            s.setHallNumber(rs.getInt("hall_number"));
            list.add(s);
        }
        return list;
    }

    public void save(Showtime s) throws Exception {
        Connection c = DatabaseManager.getInstance().getConnection();
        PreparedStatement ps = c.prepareStatement(
                "INSERT INTO showtimes(movie_id,start_time,hall_number) VALUES (?,?,?)");
        ps.setInt(1, s.getMovieId());
        ps.setTimestamp(2, s.getStartTime());
        ps.setInt(3, s.getHallNumber());
        ps.executeUpdate();
    }
}
