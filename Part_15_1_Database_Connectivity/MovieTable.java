import java.sql.*;

public class MovieTable {
    static void sql(Connection conn, String text) throws SQLException {
        try (var ps = conn.prepareStatement(text)) {
            System.out.println(ps.executeUpdate() + " rows changed");
        }
    }

    static void show(Connection conn) throws SQLException {
        var ps = conn.prepareStatement("SELECT * FROM movies");
        var rs = ps.executeQuery();
        while (rs.next()) {
            System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " + rs.getString(3));
        }
    }

    public static void main(String[] args) throws SQLException {
        try (Connection conn = DriverManager.getConnection("jdbc:hsqldb:mem:netflix")) {
            sql(conn, "CREATE TABLE movies (id INTEGER, title VARCHAR(50), rating DECIMAL(3,1))");
            sql(conn, "INSERT INTO movies VALUES (1, 'Dune', 8.0), (2, 'Up', 8.3), (3, 'Heat', 8.3)");
            show(conn);
            sql(conn, "UPDATE movies SET rating = 8.5 WHERE id = 1");
            sql(conn, "UPDATE movies SET rating = 9.9 WHERE title = 'Jaws'");
            sql(conn, "delete from movies where title = 'Heat'");
            show(conn);
            sql(conn, "UPDATE movies SET rating = 0.5");
            show(conn);
        }
    }
}
