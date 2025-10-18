package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    static {
        try {
            Class.forName(DBPropertiesLoader.get("driver"));
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("JDBC Driver not found: " + e.getMessage(), e);
        }
    }

    public static Connection getConnection() throws SQLException {
        String url = DBPropertiesLoader.get("url");
        String user = DBPropertiesLoader.get("user");
        String password = DBPropertiesLoader.get("password");
        return DriverManager.getConnection(url, user, password);
    }
}
