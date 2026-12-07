package cl.welli.torneogo.model;

import java.sql.Date;

public class TLiga extends Torneo{
    private int jornadas;
    private int arbitros;

    public TLiga(String id, String nombre, Date fechaInicio, String organizador, int estado, int categoria, int jornadas, int arbitros) {
        super(id, nombre, fechaInicio, organizador, estado, categoria);
        this.jornadas = jornadas;
        this.arbitros = arbitros;
    }

    public int getArbitros() {
        return arbitros;
    }

    public int getJornadas() {
        return jornadas;
    }

    @Override
    public String toString() {
        return "TLiga{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", fechaInicio=" + fechaInicio +
                ", organizador='" + organizador +
                ", estado=" + estado +
                ", categoria=" + categoria +
                ", jornadas=" + jornadas +
                ", arbitros=" + arbitros +
                '}';
    }

    @Override
    public double calcularCosto() {
        return 0;
    }

    @Override
    public String getTipo() {
        return "";
    }
}
