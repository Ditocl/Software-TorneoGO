package cl.welli.torneogo.db;

import cl.welli.torneogo.model.TLiga;
import cl.welli.torneogo.model.TRelampago;
import cl.welli.torneogo.model.Torneo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TorneoDAO {
    public static List<List<Torneo>> getTorneos() throws Exception {
        String sqlT_liga = "SELECT id_torneo, nombre_torneo, fecha_inicio, fk_org, fk_est, fk_cat, jornadas, arbitros FROM TORNEO INNER JOIN T_LIGA ON t_liga.pk_torneo = torneo.id_torneo";
        String sqlT_relampago = "SELECT id_torneo, nombre_torneo, fecha_inicio, fk_org, fk_est, fk_cat, cant_canchas, horas_cancha FROM TORNEO INNER JOIN T_RELAMPAGO ON t_relampago.pk_torneo = torneo.id_torneo";

        Connection con = DBConnect.getDB();

        PreparedStatement psT_liga = con.prepareStatement(sqlT_liga);
        PreparedStatement psT_relampago = con.prepareStatement(sqlT_relampago);

        ResultSet rsT_liga = psT_liga.executeQuery();
        ResultSet rsT_relampago = psT_relampago.executeQuery();

        List<List<Torneo>> torneos = new ArrayList<>();
        List<Torneo> t_liga = new ArrayList<>();
        List<Torneo> t_relampago = new ArrayList<>();


        while (rsT_liga.next()) {
            String id_torneo = rsT_liga.getString("id_torneo");
            String nombre_torneo = rsT_liga.getString("nombre_torneo");
            Date fecha_inicio = rsT_liga.getDate("fecha_inicio");
            String fk_org = rsT_liga.getString("fk_org");
            int fk_est = rsT_liga.getInt("fk_est");
            int fk_cat = rsT_liga.getInt("fk_cat");

            t_liga.add(new TLiga(id_torneo, nombre_torneo, fecha_inicio, fk_org, fk_est, fk_cat));
        }

        while (rsT_relampago.next()) {
            String id_torneo = rsT_relampago.getString("id_torneo");
            String nombre_torneo = rsT_relampago.getString("nombre_torneo");
            Date fecha_inicio = rsT_relampago.getDate("fecha_inicio");
            String fk_org = rsT_relampago.getString("fk_org");
            int fk_est = rsT_relampago.getInt("fk_est");
            int fk_cat = rsT_relampago.getInt("fk_cat");

            t_relampago.add(new TRelampago(id_torneo, nombre_torneo, fecha_inicio, fk_org, fk_est, fk_cat));
        }

        torneos.add(t_liga);
        torneos.add(t_relampago);
        return torneos;
    }

    public static void addTorneo() {
    }
}
