package app.repository;

import app.model.Movie;
import app.utils.DatabaseManager;
import org.springframework.stereotype.Repository;
import java.sql.*;
import java.util.*;

@Repository
public class MovieRepository {
    public List<Movie> findAll() throws Exception {
        List<Movie> list=new ArrayList<>();
        Connection c=DatabaseManager.getInstance().getConnection();
        ResultSet rs=c.prepareStatement("select * from movies").executeQuery();
        while(rs.next()){
            Movie m=new Movie();
            m.setId(rs.getInt("id"));
            m.setTitle(rs.getString("title"));
            m.setDurationMinutes(rs.getInt("duration_minutes"));
            m.setGenre(rs.getString("genre"));
            m.setDirector(rs.getString("director"));
            list.add(m);
        }
        return list;
    }

    public void save(Movie m) throws Exception {
        Connection c=DatabaseManager.getInstance().getConnection();
        PreparedStatement ps=c.prepareStatement(
                "insert into movies(title,duration_minutes,genre,director) values(?,?,?,?)");
        ps.setString(1,m.getTitle());
        ps.setInt(2,m.getDurationMinutes());
        ps.setString(3,m.getGenre());
        ps.setString(4,m.getDirector());
        ps.executeUpdate();
    }
}
