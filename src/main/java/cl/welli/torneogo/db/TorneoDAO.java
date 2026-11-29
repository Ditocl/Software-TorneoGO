package cl.welli.torneogo.db;

import cl.welli.torneogo.model.Torneo;

import java.sql.*;
import java.util.List;

public class TorneoDAO {
    public static List<Torneo> getTorneos() throws Exception {
        String t_liga = "SELECT id_torneo, nombre_torneo, fecha_inicio, fk_org, fk_est, fk_cat, jornadas, arbitros FROM TORNEO INNER JOIN T_LIGA ON t_liga.pk_torneo = torneo.id_torneo";
        String t_relampago = "SELECT id_torneo, nombre_torneo, fecha_inicio, fk_org, fk_est, fk_cat, cant_canchas, horas_cancha FROM TORNEO INNER JOIN T_RELAMPAGO ON t_relampago.pk_torneo = torneo.id_torneo";

        Connection con = DBConnect.getDB();

        PreparedStatement psT_liga = con.prepareStatement(t_liga);
        PreparedStatement psT_relampago = con.prepareStatement(t_relampago);

        return List.of();
    }

    public static void addTorneo() {
    }
}
