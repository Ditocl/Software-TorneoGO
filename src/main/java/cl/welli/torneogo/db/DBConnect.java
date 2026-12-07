package cl.welli.torneogo.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnect {

    public static Connection getDB() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/torneogo"; /*db para testear conexión*/
        String user = "root";
        String pass = "";
        return DriverManager.getConnection(url, user, pass);
    }
}

