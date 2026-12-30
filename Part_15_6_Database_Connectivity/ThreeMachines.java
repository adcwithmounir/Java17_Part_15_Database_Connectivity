import java.sql.*;

public class ThreeMachines {
    static void sql(Connection conn, String text) throws SQLException {
        try (var ps = conn.prepareStatement(text)) {
            ps.execute();
        }
    }

    public static void main(String[] args) throws SQLException {
        try (Connection conn = DriverManager.getConnection("jdbc:hsqldb:mem:netflix")) {
            sql(conn, "CREATE TABLE movies (title VARCHAR(50), likes INTEGER)");
            sql(conn, "INSERT INTO movies VALUES ('Dune', 5), ('Up', 2)");

            sql(conn, "CREATE PROCEDURE like_movie(IN movie VARCHAR(50)) MODIFIES SQL DATA "
            + "UPDATE movies SET likes = likes + 1 WHERE title = movie");

            try (var cs = conn.prepareCall("{call like_movie(?)}")) {
                cs.setString(1, "Dune");
                cs.execute();
                cs.setString("movie", "Up");
                cs.execute();
            }

            sql(conn, "CREATE PROCEDURE count_likes(OUT total INTEGER) READS SQL DATA "
            + "SELECT SUM(likes) INTO total FROM movies");

            try (var cs = conn.prepareCall("{?= call count_likes(?)}")) {
                cs.registerOutParameter(1, Types.INTEGER);
                cs.execute();
                System.out.println("Likes: " + cs.getInt(1));
            }

            sql(conn, "CREATE PROCEDURE add_tax(INOUT price INTEGER) SET price = price * 2");

            try (var cs = conn.prepareCall("{call add_tax(?)}")) {
                cs.setInt(1, 10);
                cs.registerOutParameter(1, Types.INTEGER);
                cs.execute();
                System.out.println("Price: " + cs.getInt(1) + " dollars");
            }
        }
    }
}
