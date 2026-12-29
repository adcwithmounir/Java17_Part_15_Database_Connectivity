import java.sql.*;

public class DoorOpener {
    static void open(String url) {
        try (Connection conn = DriverManager.getConnection(url)) {
            System.out.println("Open: " + url);
        } catch (SQLException e) {
            System.out.println("Closed: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        open("jdbc:hsqldb:mem:netflix");
        open("jbdc:hsqldb:mem:netflix");
        open("jdbc:mysql://localhost/netflix");
        open("jdbc:hsqldb:mem:netflix", "SA", "");
        open("jdbc:hsqldb:mem:netflix", "SA", "popcorn");
    }

    static void open(String url, String user, String password) {
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            System.out.println("Open for " + user);
        } catch (SQLException e) {
            System.out.println("Closed: " + e.getMessage());
        }
    }
}
