import java.sql.*;

public class CoinSender {
    static void move(Connection conn, String name, int coins) throws SQLException {
        var sql = "UPDATE wallet SET coins = coins + ? WHERE name = ?";
        try (var ps = conn.prepareStatement(sql)) {
            ps.setInt(1, coins);
            ps.setString(2, name);
            ps.executeUpdate();
        }
    }

    static void send(Connection conn, String from, String to, int coins) throws SQLException {
        move(conn, from, -coins);
        if (to.isBlank()) throw new SQLException("Who is your friend?");
        move(conn, to, coins);
    }

    static void show(Connection conn) throws SQLException {
        var sql = "SELECT * FROM wallet ORDER BY name";
        try (var ps = conn.prepareStatement(sql); var rs = ps.executeQuery()) {
            while (rs.next()) {
                System.out.println(rs.getString("name") + ": " + rs.getInt("coins"));
            }
        }
    }

    public static void main(String[] args) throws SQLException {
        try (Connection conn = DriverManager.getConnection("jdbc:hsqldb:mem:bank")) {
            conn.prepareStatement("CREATE TABLE wallet (name VARCHAR(20), coins INT)").executeUpdate();
            conn.prepareStatement("INSERT INTO wallet VALUES ('Neo', 100), ('Trinity', 0)").executeUpdate();
            conn.setAutoCommit(false);

            try {
                send(conn, "Neo", "Trinity", 20);
                conn.commit();
            } catch (SQLException e) {
                System.out.println(e.getMessage());
                conn.rollback();
            }
            show(conn);
        }
    }
}
