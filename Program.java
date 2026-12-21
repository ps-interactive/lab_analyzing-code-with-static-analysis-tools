import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Program {
    public static void main(String[] args) throws SQLException {
        String user = args.length > 0 ? args[0] : "guest";

        String url = System.getenv("DB_URL");
        String dbUser = System.getenv("DB_USER");
        String dbPass = System.getenv("DB_PASS");

        try (Connection conn = DriverManager.getConnection(url, dbUser, dbPass)) {

            // Parameterized query — no concatenation, no injection
            String sql = "SELECT * FROM users WHERE name = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, user);

                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        String role = rs.getString("role");

                        // Proper string comparison
                        if ("admin".equals(role)) {
                            System.out.println("Admin: " + rs.getString("name"));
                        }
                    }
                }
            }
        }
    }
}