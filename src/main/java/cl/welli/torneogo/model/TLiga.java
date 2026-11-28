package cl.welli.torneogo.model;

import java.sql.Date;

public class TLiga extends Torneo{
    protected TLiga(String id, String nombre, Date fechaInicio, String organizador, int estado, int categoria) {
        super(id, nombre, fechaInicio, organizador, estado, categoria);
    }
}
