import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Program {
    public static void main(String[] args) throws Exception {
        String user = args.length > 0 ? args[0] : "guest";

        int x = 1;
        x = 2;
    
        String url = System.getenv("DB_URL");
        String dbUser = System.getenv("DB_USER");
        String dbPass = System.getenv("DB_PASS");

        // Command injection — FindSecBugs flags this
        Runtime.getRuntime().exec("echo " + user);

        try (Connection conn = DriverManager.getConnection(url, dbUser, dbPass);
             Statement st = conn.createStatement()) {

            String sql = "SELECT * FROM users WHERE name = '" + user + "'";
            try (ResultSet rs = st.executeQuery(sql)) {
                while (rs.next()) {
                    String role = rs.getString("role");
                    if (role == "admin") {
                        System.out.println("Admin: " + rs.getString("name"));
                    }
                }
            }
        }
    }
}