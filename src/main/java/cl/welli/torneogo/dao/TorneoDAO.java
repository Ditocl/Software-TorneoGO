package cl.welli.torneogo.dao;

import cl.welli.torneogo.model.Torneo;

import java.sql.SQLException;
import java.util.List;

public interface TorneoDAO {
    List<List<Torneo>> getTorneosOrg(String org_id) throws SQLException;
    void addTorneo(Torneo t) throws SQLException;
    void updateTorneo(Torneo t) throws SQLException;
    void removeTorneo(Torneo t) throws SQLException;
    String siguienteId() throws SQLException;
}