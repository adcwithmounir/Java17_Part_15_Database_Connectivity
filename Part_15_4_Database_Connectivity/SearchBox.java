import java.sql.*;

public class SearchBox {
    public static void main(String[] args) throws SQLException {
        try (Connection conn = DriverManager.getConnection("jdbc:hsqldb:mem:shop")) {
            conn.prepareStatement("CREATE TABLE users (name VARCHAR(30))").executeUpdate();

            var sql = "INSERT INTO users VALUES (?)";
            try (var ps = conn.prepareStatement(sql)) {
                for (var name : new String[] { "Neo", "Trinity", "Morpheus" }) {
                    ps.setString(1, name);
                    System.out.println(name + ": " + ps.executeUpdate());
                }
            }

            unsafe(conn, "Neo");
            safe(conn, "Neo");

            String attack = "x' OR '1'='1";
            unsafe(conn, attack);
            safe(conn, attack);
        }
    }

    static void unsafe(Connection conn, String name) throws SQLException {
        var sql = "SELECT COUNT(*) FROM users WHERE name = '" + name + "'";
        try (var ps = conn.prepareStatement(sql); var rs = ps.executeQuery()) {
            rs.next();
            System.out.println("unsafe finds " + rs.getInt(1));
        }
    }

    static void safe(Connection conn, String name) throws SQLException {
        var sql = "SELECT COUNT(*) FROM users WHERE name = ?";
        try (var ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            try (var rs = ps.executeQuery()) {
                rs.next();
                System.out.println("safe finds " + rs.getInt(1));
            }
        }
    }
}
