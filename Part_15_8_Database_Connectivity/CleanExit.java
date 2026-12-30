import java.sql.*;

public class CleanExit {
    static AutoCloseable bell(String name) {
        return () -> System.out.println(name + " is closing");
    }

    static void report(SQLException e) {
        System.out.println(e.getMessage());
        System.out.println("state " + e.getSQLState() + ", code " + e.getErrorCode());
    }

    public static void main(String[] args) throws Exception {
        String url = "jdbc:hsqldb:mem:netflix";
        Connection saved;
        try (Connection conn = DriverManager.getConnection(url); var door1 = bell("Connection")) {
            saved = conn;
            conn.prepareStatement("CREATE TABLE movies (title VARCHAR(50))").executeUpdate();
            conn.prepareStatement("INSERT INTO movies VALUES ('Dune')").executeUpdate();

            String sql = "SELECT title FROM movies";
            try (var ps = conn.prepareStatement(sql); var door2 = bell("Statement");
            var rs = ps.executeQuery(); var door3 = bell("ResultSet")) {
                rs.next();
                System.out.println("Reading " + rs.getString(1));
            }

            try {
                conn.prepareStatement("SELECT * FROM films");
            } catch (SQLException e) {
                report(e);
            }
        }

        try {
            saved.prepareStatement("SELECT * FROM movies");
        } catch (SQLException e) {
            report(e);
        }
    }
}
