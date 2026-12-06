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
        List<List<Torneo>> torneos = new ArrayList<>();

        try (Connection con = DBConnect.getDB();
             PreparedStatement psT_liga = con.prepareStatement(sqlT_liga);
             PreparedStatement psT_relampago = con.prepareStatement(sqlT_relampago);

             ResultSet rsT_liga = psT_liga.executeQuery();
             ResultSet rsT_relampago = psT_relampago.executeQuery()) {

            List<Torneo> t_liga = new ArrayList<>();
            List<Torneo> t_relampago = new ArrayList<>();

//torneo liga
            while (rsT_liga.next()) {
                String id_torneo = rsT_liga.getString("id_torneo");
                String nombre_torneo = rsT_liga.getString("nombre_torneo");
                Date fecha_inicio = rsT_liga.getDate("fecha_inicio");
                String fk_org = rsT_liga.getString("fk_org");
                int fk_est = rsT_liga.getInt("fk_est");
                int fk_cat = rsT_liga.getInt("fk_cat");
                int jornadas = rsT_liga.getInt("jornadas");
                int arbitros = rsT_liga.getInt("arbitros");

                t_liga.add(new TLiga(id_torneo, nombre_torneo, fecha_inicio, fk_org, fk_est, fk_cat, jornadas, arbitros));
            }
//torneo relampago
            while (rsT_relampago.next()) {
                String id_torneo = rsT_relampago.getString("id_torneo");
                String nombre_torneo = rsT_relampago.getString("nombre_torneo");
                Date fecha_inicio = rsT_relampago.getDate("fecha_inicio");
                String fk_org = rsT_relampago.getString("fk_org");
                int fk_est = rsT_relampago.getInt("fk_est");
                int fk_cat = rsT_relampago.getInt("fk_cat");
                int cant_canchas = rsT_relampago.getInt("cant_canchas");
                int horas_cancha = rsT_relampago.getInt("horas_cancha");

                t_relampago.add(new TRelampago(id_torneo, nombre_torneo, fecha_inicio, fk_org, fk_est, fk_cat, cant_canchas, horas_cancha));
            }

            torneos.add(t_liga);
            torneos.add(t_relampago);
        }

        return torneos;
    }

    public static void addTorneo(Torneo t) throws Exception {
        Connection con = DBConnect.getDB();

            //datos comunes a tabla torneo
            String sqlTorneo = "INSERT INTO TORNEO (id_torneo, nombre_torneo, fecha_inicio, fk_org, fk_est, fk_cat) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sqlTorneo);
            ps.setString(1, t.getId());
            ps.setString(2, t.getNombre());
            ps.setDate(3, t.getFechaInicio());
            ps.setString(4, t.getOrganizador());
            ps.setInt(5, t.getEstado());
            ps.setInt(6, t.getCategoria());
            ps.executeUpdate();
            //si es liga -> a la tabla liga
            if (t instanceof TLiga) {
                TLiga liga = (TLiga) t;
                String sqlLiga = "INSERT INTO T_LIGA (pk_torneo, jornadas, arbitros) VALUES (?, ?, ?)";
                PreparedStatement psLiga = con.prepareStatement(sqlLiga);
                psLiga.setString(1, liga.getId());
                psLiga.setInt(2, liga.getJornadas());
                psLiga.setInt(3, liga.getArbitros());
                psLiga.executeUpdate();
              //si es relampago -> a la tabla relampago
            } else if (t instanceof TRelampago) {
                TRelampago rel = (TRelampago) t;
                String sqlRel = "INSERT INTO T_RELAMPAGO (pk_torneo, cant_canchas, horas_cancha) VALUES (?, ?, ?)";
                PreparedStatement psRel = con.prepareStatement(sqlRel);
                psRel.setString(1, rel.getId());
                psRel.setInt(2, rel.getCantCanchas());
                psRel.setInt(3, rel.getHorasCanchas());
                psRel.executeUpdate();
            }

    }

    public static void removeTorneo(Torneo t) throws Exception {
        Connection con = DBConnect.getDB();
        String sqlDel = "DELETE FROM TORNEO WHERE id_torneo = ?";
        String sqlDel_liga = "DELETE FROM T_LIGA WHERE pk_torneo = ?";
        String sqlDel_rel = "DELETE FROM T_RELAMPAGO WHERE pk_torneo = ?";
        PreparedStatement psDel = con.prepareStatement(sqlDel);
        if (t instanceof TLiga) {
            PreparedStatement psDel_liga = con.prepareStatement(sqlDel_liga);
            psDel_liga.setString(1,t.getId());
            psDel_liga.executeUpdate();
        } else if (t instanceof TRelampago) {
            PreparedStatement psDel_rel = con.prepareStatement(sqlDel_rel);
            psDel_rel.setString(1,t.getId());
            psDel_rel.executeUpdate();
        }
        psDel.executeUpdate();
    }
}
