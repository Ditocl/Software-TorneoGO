package cl.welli.torneogo.dao;

import cl.welli.torneogo.db.DBConnect;
import cl.welli.torneogo.model.TLiga;
import cl.welli.torneogo.model.TRelampago;
import cl.welli.torneogo.model.Torneo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TorneoDAOMySQL implements TorneoDAO {
    /** @return Devuelve los torneos en una Lista de Listas que contienen los dos tipos de torneo en el siguiente formato [[Ligas...], [Relampago...]]*/
    public List<List<Torneo>> getTorneosOrg(String org_id) throws SQLException {
        String sqlT_liga = "SELECT id_torneo, nombre_torneo, fecha_inicio, fk_org, fk_est, fk_cat, jornadas, arbitros FROM TORNEO INNER JOIN T_LIGA ON t_liga.pk_torneo = torneo.id_torneo WHERE fk_org = ?";
        String sqlT_relampago = "SELECT id_torneo, nombre_torneo, fecha_inicio, fk_org, fk_est, fk_cat, cant_canchas, horas_cancha FROM TORNEO INNER JOIN T_RELAMPAGO ON t_relampago.pk_torneo = torneo.id_torneo WHERE fk_org = ?";
        List<List<Torneo>> torneos = new ArrayList<>();

        try (Connection con = DBConnect.getDB();
             PreparedStatement psT_liga = con.prepareStatement(sqlT_liga);
             PreparedStatement psT_relampago = con.prepareStatement(sqlT_relampago)) {

            List<Torneo> t_liga = new ArrayList<>();
            List<Torneo> t_relampago = new ArrayList<>();

            psT_liga.setString(1, org_id);
            psT_relampago.setString(1,org_id);

//torneo liga
            try (ResultSet rsT_liga = psT_liga.executeQuery();
                 ResultSet rsT_relampago = psT_relampago.executeQuery()) {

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
            }
            torneos.add(t_liga);
            torneos.add(t_relampago);
        }

        return torneos;
    }


    public void addTorneo(Torneo t) throws SQLException {

        String sqlTorneo = "INSERT INTO TORNEO (id_torneo, nombre_torneo, fecha_inicio, fk_org, fk_est, fk_cat) VALUES (?, ?, ?, ?, ?, ?)";
        String sqlTipo = "";
        if (t instanceof TLiga) {
            sqlTipo = "INSERT INTO T_LIGA (pk_torneo, jornadas, arbitros) VALUES (?, ?, ?)";
        } else if (t instanceof TRelampago) {
            sqlTipo = "INSERT INTO T_RELAMPAGO (pk_torneo, cant_canchas, horas_cancha) VALUES (?, ?, ?)";
        }

        try (Connection con = DBConnect.getDB();
             PreparedStatement psTorneo = con.prepareStatement(sqlTorneo);
             PreparedStatement psTipo = con.prepareStatement(sqlTipo)) {
            psTorneo.setString(1, t.getId());
            psTorneo.setString(2, t.getNombre());
            psTorneo.setDate(3, t.getFechaInicio());
            psTorneo.setString(4, t.getOrganizador());
            psTorneo.setInt(5, t.getEstado());
            psTorneo.setInt(6, t.getCategoria());
            psTorneo.executeUpdate();
            //si es liga -> a la tabla liga
            if (t instanceof TLiga liga) {
                psTipo.setString(1, liga.getId());
                psTipo.setInt(2, liga.getJornadas());
                psTipo.setInt(3, liga.getArbitros());
                psTipo.executeUpdate();
                //si es relampago -> a la tabla relampago
            } else if (t instanceof TRelampago rel) {
                psTipo.setString(1, rel.getId());
                psTipo.setInt(2, rel.getCanchas());
                psTipo.setInt(3, rel.getHoras());
                psTipo.executeUpdate();
            }
        }

    }

    @Override
    public void updateTorneo(Torneo t) throws SQLException {
        String sqlTorneo = "UPDATE TORNEO SET nombre_torneo = ?, fecha_inicio = ?, fk_est = ?, fk_cat = ? WHERE id_torneo = ?";
        String sqlTipo = "";
        if (t instanceof TLiga) {
            sqlTipo = "UPDATE T_LIGA SET jornadas = ?, arbitros = ? WHERE pk_torneo = ?";
        } else if (t instanceof TRelampago) {
            sqlTipo = "UPDATE T_RELAMPAGO SET cant_canchas = ?, horas_cancha = ? WHERE pk_torneo = ?";
        }

        try (Connection con = DBConnect.getDB();
             PreparedStatement psTorneo = con.prepareStatement(sqlTorneo);
             PreparedStatement psTipo = con.prepareStatement(sqlTipo)) {
            psTorneo.setString(1, t.getNombre());
            psTorneo.setDate(2, t.getFechaInicio());
            psTorneo.setString(3, t.getOrganizador());
            psTorneo.setInt(4, t.getEstado());
            psTorneo.setInt(5, t.getCategoria());
            psTorneo.executeUpdate();
            //si es liga -> a la tabla liga
            if (t instanceof TLiga liga) {
                psTipo.setInt(1, liga.getJornadas());
                psTipo.setInt(2, liga.getArbitros());
                psTipo.setString(3, liga.getId());
                psTipo.executeUpdate();
                //si es relampago -> a la tabla relampago
            } else if (t instanceof TRelampago rel) {
                psTipo.setInt(1, rel.getCanchas());
                psTipo.setInt(2, rel.getHoras());
                psTipo.setString(3, rel.getId());
                psTipo.executeUpdate();
            }
        }
    }

    public void removeTorneo(Torneo t) throws SQLException {
        String sqlDel = "DELETE FROM TORNEO WHERE id_torneo = ?";
        String sqlTorneo = "";
        if (t instanceof TLiga) {
            sqlTorneo = "DELETE FROM T_LIGA WHERE pk_torneo = ?";
        } else if (t instanceof TRelampago) {
            sqlTorneo = "DELETE FROM T_RELAMPAGO WHERE pk_torneo = ?";
        }

        try (Connection con = DBConnect.getDB();
             PreparedStatement psDel = con.prepareStatement(sqlDel);
             PreparedStatement psTorneo = con.prepareStatement(sqlTorneo)) {
            psTorneo.setString(1,t.getId());
            psDel.setString(1,t.getId());
            psTorneo.executeUpdate();
            psDel.executeUpdate();
        }
    }

    @Override
    public String siguienteId() throws SQLException {
        String sql = "SELECT MAX(id_torneo) FROM TORNEO";
        try (Connection con = DBConnect.getDB();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery()) {
            rs.next();
            String ultimo_id = rs.getString(1);
            if (ultimo_id == null) {
                return "TOR-0001";
            }
            int numeros = Integer.parseInt(ultimo_id.replace("TOR-", ""));
            return String.format("TOR-%04d",numeros+1);

        }
    }
}