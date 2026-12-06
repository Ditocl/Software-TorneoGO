package cl.welli.torneogo.dao;

import cl.welli.torneogo.model.Torneo;

import java.sql.SQLException;
import java.util.List;

public interface TorneoDAO {
    List<Torneo> getTorneos() throws SQLException;
    boolean addTorneo(Torneo t) throws SQLException;
    boolean updateTorneo(Torneo t) throws SQLException;
    boolean removeTorneo(Torneo t) throws SQLException;
    boolean existeTorneo(String id) throws SQLException;
}