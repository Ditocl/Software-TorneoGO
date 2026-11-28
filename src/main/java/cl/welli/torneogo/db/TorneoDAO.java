package cl.welli.torneogo.db;

import cl.welli.torneogo.model.Torneo;

import java.sql.*;
import java.util.List;

public class TorneoDAO {
    public static List<Torneo> getTorneos() throws Exception {
        String torneo = "SELECT * FROM TORNEO";
        String t_liga = "SELECT * FROM T_LIGA";
        String t_relampago = "SELECT * FROM T_RELAMPAGO";

        Connection con = DBConnect.getDB();

        PreparedStatement psTorneo = con.prepareStatement(torneo);
        PreparedStatement psT_liga = con.prepareStatement(t_liga);
        PreparedStatement psT_relampago = con.prepareStatement(t_relampago);

        return List.of();
    }

    public static void addTorneo() {
    }
}
