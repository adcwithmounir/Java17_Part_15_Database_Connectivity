import java.sql.*;

public class BehindTheCurtain {
    static void name(Class<?> type, Object object) {
        System.out.println(type.getSimpleName() + ": " + object.getClass().getName());
    }

    public static void main(String[] args) throws SQLException {
        String url = "jdbc:hsqldb:mem:netflix";
        name(Driver.class, DriverManager.getDriver(url));

        try (Connection conn = DriverManager.getConnection(url)) {
            name(Connection.class, conn);
            conn.prepareStatement("CREATE TABLE movies (title VARCHAR(50))").executeUpdate();
            conn.prepareStatement("INSERT INTO movies VALUES ('Dune')").executeUpdate();

            String sql = "SELECT title FROM movies";
            try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
                name(PreparedStatement.class, ps);
                name(ResultSet.class, rs);
                while (rs.next()) {
                    System.out.println("Movie: " + rs.getString(1));
                }
            }
        }
    }
}
