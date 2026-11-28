package cl.welli.torneogo.db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnect {

    public static Connection getDB() throws Exception {
        String url = "jdbc:mysql://localhost:3306/test"; /*db para testear conexión*/
        String user = "root";
        String pass = "";
        return DriverManager.getConnection(url, user, pass);
    }
}

