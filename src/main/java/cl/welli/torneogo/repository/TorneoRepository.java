package cl.welli.torneogo.repository;

import cl.welli.torneogo.dao.TorneoDAOMySQL;
import cl.welli.torneogo.model.Organizador;
import cl.welli.torneogo.model.Torneo;

import java.sql.SQLException;
import java.util.List;

public class TorneoRepository {

    TorneoDAOMySQL dao = new TorneoDAOMySQL();

    public List<List<Torneo>> getTorneos(Organizador org) {
        try {
            return dao.getTorneosOrg(org.getId_org());
        } catch (Exception e) {
            System.out.println("Error al cargar torneos: " + e);
        }
        return null;
    }

    public void agregar(Torneo t) throws SQLException {
        dao.addTorneo(t);
    }

    public void actualizar(Torneo t) throws SQLException {
        dao.updateTorneo(t);
    }

    public void borrar(Torneo t) throws SQLException {
        dao.removeTorneo(t);
    }

    public String siguienteId() throws SQLException {
        return dao.siguienteId();
    }

}
