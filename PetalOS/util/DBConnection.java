package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Single place that knows how to open a connection to petalos_db.
 * Every DAO calls DBConnection.getConnection() and closes it itself
 * via try-with-resources, so no pooling is needed for this app's scale.
 *
 * Update DB_USER / DB_PASSWORD below to match your local MySQL setup.
 */
public class DBConnection {

    private static final String DB_URL =
            "jdbc:mysql://localhost:3306/petalos_db?useSSL=false&serverTimezone=UTC";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "@cholebhature";

    static {
        try {
            // Not strictly required with modern JDBC + Connector/J 9.x
            // (auto-registered via META-INF/services), but kept explicit
            // so a clear ClassNotFoundException surfaces early if the
            // driver jar isn't on the classpath.
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL Connector/J driver not found on classpath.");
            e.printStackTrace();
        }
    }

    private DBConnection() {
        // utility class - not meant to be instantiated
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }
}
