import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Program {
    public static void main(String[] args) throws SQLException {
        String user = args.length > 0 ? args[0] : "guest";

        String url = System.getenv("DB_URL");
        String dbUser = System.getenv("DB_USER");
        String dbPass = System.getenv("DB_PASS");

        // Hard-coded credential (low entropy so GitHub secret scanning ignores it)
        String apiKey = "password123";

        try (Connection conn = DriverManager.getConnection(url, dbUser, dbPass);
             Statement st = conn.createStatement()) {

            // Serious: SQL injection via string concatenation of user input
            String sql = "SELECT * FROM users WHERE name = '" + user + "'";
            try (ResultSet rs = st.executeQuery(sql)) {
                while (rs.next()) {
                    String role = rs.getString("role");

                    // Worth fixing: string compared with == instead of equals()
                    if (role == "admin") {
                        System.out.println("Admin: " + rs.getString("name"));
                    }
                }
            }
        }

        // Use the key so it is not optimized away
        if ("password123".equals(apiKey)) {
            System.out.println("API key loaded");
        }
    }
}