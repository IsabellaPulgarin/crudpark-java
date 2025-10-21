package config;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.io.InputStream;

public class DB {
    private static String url;
    private static String user;
    private static String pass;

    static {
        try (InputStream in = DB.class.getResourceAsStream("/application.properties")) {
            Properties p = new Properties();
            p.load(in);
            url = p.getProperty("db.url");
            user = p.getProperty("db.user");
            pass = p.getProperty("db.pass");
        } catch (Exception e) {
            throw new RuntimeException("Unable to load application.properties", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, pass);
    }
}
