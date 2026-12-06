package cl.welli.torneogo.repository;

import cl.welli.torneogo.dao.TorneoDAO;
import cl.welli.torneogo.model.TLiga;
import cl.welli.torneogo.model.TRelampago;
import cl.welli.torneogo.model.Torneo;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.SQLException;

public class TorneoRepository {

    private final TorneoDAO dao;

    private final ObservableList<TLiga> ligas = FXCollections.observableArrayList();
    private final ObservableList<TRelampago> relampagos = FXCollections.observableArrayList();

    public TorneoRepository(TorneoDAO dao) {
        this.dao = dao;
    }
    public ObservableList<TLiga> getLigas() {
        return ligas;
    }

    public ObservableList<TRelampago> getRelampagos() {
        return relampagos;
    }

    public void cargar() {
        try {
            ligas.clear();
            relampagos.clear();
            for (Torneo t : dao.getTorneos()) {
                if (t instanceof TLiga liga) ligas.add(liga);
                else if (t instanceof TRelampago rel) relampagos.add(rel);
            }
        } catch (SQLException e) {
            throw new RuntimeException("No se pudieron cargar los torneos.", e);
        }
    }


    public void agregar(Torneo t) {
        validar(t);
        try {
            if (dao.existeTorneo(t.getId())) {
                throw new IllegalArgumentException("Ya existe un torneo con el ID " + t.getId() + ".");
            }
            dao.addTorneo(t);
            agregarEnLista(t);
        } catch (SQLException e) {
            throw new RuntimeException("No se pudo guardar el torneo.", e);
        }
    }

    public void editar(Torneo t) {
        validar(t);
        try {
            dao.updateTorneo(t);
            quitarDeLista(t.getId());
            agregarEnLista(t);
        } catch (SQLException e) {
            throw new RuntimeException("No se pudo actualizar el torneo.", e);
        }
    }

    public void borrar(Torneo t) {
        if (t == null) {
            throw new IllegalArgumentException("Selecciona un torneo para borrar.");
        }
        try {
            dao.removeTorneo(t);
            quitarDeLista(t.getId());
        } catch (SQLException e) {
            throw new RuntimeException("No se pudo borrar el torneo.", e);
        }
    }

    private void agregarEnLista(Torneo t) {
        if (t instanceof TLiga liga) ligas.add(liga);
        else if (t instanceof TRelampago rel) relampagos.add(rel);
    }

    private void quitarDeLista(String id) {
        ligas.removeIf(l -> l.getId().equals(id));
        relampagos.removeIf(r -> r.getId().equals(id));
    }

    private void validar(Torneo t) {
        if (t == null) throw new IllegalArgumentException("Faltan los datos del torneo.");
        if (vacio(t.getId()) || t.getId().length() > 8)
            throw new IllegalArgumentException("El ID es obligatorio y tiene máximo 8 caracteres.");
        if (vacio(t.getNombre()) || t.getNombre().length() > 20)
            throw new IllegalArgumentException("El nombre es obligatorio y tiene máximo 20 caracteres.");
        if (t.getFechaInicio() == null)
            throw new IllegalArgumentException("Elige la fecha de inicio.");
        if (vacio(t.getOrganizador()))
            throw new IllegalArgumentException("Elige un organizador.");
        if (!(t instanceof TLiga) && !(t instanceof TRelampago))
            throw new IllegalArgumentException("Elige el tipo de torneo (Liga o Relámpago).");
    }

    private boolean vacio(String s) {
        return s == null || s.isBlank();
    }
}
