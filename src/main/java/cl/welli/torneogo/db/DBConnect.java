package cl.welli.torneogo.db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnect {

    public static Connection getDB() throws Exception {
        String url = "jdbc:mysql://localhost:3306/animales"; /*db para testear conexión*/
        String user = "root";
        String pass = "";
        Connection conn = DriverManager.getConnection(url, user, pass);
        return conn;
    }
}

