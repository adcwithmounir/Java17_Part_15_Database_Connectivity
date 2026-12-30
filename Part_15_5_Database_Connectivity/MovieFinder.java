import java.sql.*;
import java.util.*;

public class MovieFinder {
    record Movie(int id, String title, Double rating) {}

    public static void main(String[] args) throws SQLException {
        try (Connection conn = DriverManager.getConnection("jdbc:hsqldb:mem:netflix")) {
            var create = "CREATE TABLE movies (id INTEGER, title VARCHAR(50), rating DECIMAL(3,1))";
            conn.prepareStatement(create).executeUpdate();
            var insert = "INSERT INTO movies VALUES (1,'Dune',8.0), (2,'Up',8.3), (3,'Jaws',NULL)";
            conn.prepareStatement(insert).executeUpdate();

            var ps = conn.prepareStatement("SELECT COUNT(*) FROM movies");
            var rs = ps.executeQuery();
            rs.next();
            System.out.println(rs.getInt(1) + " movies");

            find(conn, "").forEach(System.out::println);
        }
    }

    static Movie read(ResultSet rs) throws SQLException {
        double rating = rs.getDouble("rating");
        Double safe = rs.wasNull() ? null : rating;
        return new Movie(rs.getInt("id"), rs.getString("title"), safe);
    }

    static List<Movie> find(Connection conn, String word) throws SQLException {
        List<Movie> movies = new ArrayList<>();
        var sql = "SELECT * FROM movies WHERE title LIKE ? ORDER BY id";
        try (var ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + word + "%");
            try (var rs = ps.executeQuery()) {
                while (rs.next()) {
                    movies.add(read(rs));
                }
            }
        }
        return movies;
    }
}
