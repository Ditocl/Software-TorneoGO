package cl.welli.torneogo.model;

import java.sql.Date;

public class TLiga extends Torneo{
    public TLiga(String id, String nombre, Date fechaInicio, String organizador, int estado, int categoria) {
        super(id, nombre, fechaInicio, organizador, estado, categoria);
    }

    @Override
    public String toString() {
        return "TLiga{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", fechaInicio=" + fechaInicio +
                ", organizador='" + organizador + '\'' +
                ", estado=" + estado +
                ", categoria=" + categoria +
                '}';
    }
}
