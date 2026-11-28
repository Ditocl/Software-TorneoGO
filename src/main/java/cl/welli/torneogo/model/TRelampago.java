package cl.welli.torneogo.model;

import java.sql.Date;

public class TRelampago extends Torneo {
    protected TRelampago(String id, String nombre, Date fechaInicio, String organizador, int estado, int categoria) {
        super(id, nombre, fechaInicio, organizador, estado, categoria);
    }
}
