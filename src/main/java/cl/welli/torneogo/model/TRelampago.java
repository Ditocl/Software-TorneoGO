package cl.welli.torneogo.model;

import java.sql.Date;

public class TRelampago extends Torneo {
    private int cantCanchas;
    private int horasCanchas;
    private static final double COSTO_HORA_CANCHA = 30000;

    public TRelampago(String id, String nombre, Date fechaInicio, String organizador, int estado, int categoria,int cantCanchas,int horasCanchas) {
        super(id, nombre, fechaInicio, organizador, estado, categoria);
        this.cantCanchas = cantCanchas;
        this.horasCanchas = horasCanchas;
    }

    public int getCanchas() {
        return cantCanchas;
    }

    public int getHoras() {
        return horasCanchas;
    }

    @Override
    public String toString() {
        return "TRelampago{" +
                "id='" + id  +
                ", nombre='" + nombre +
                ", fechaInicio=" + fechaInicio +
                ", organizador='" + organizador +
                ", estado=" + estado +
                ", categoria=" + categoria +
                ", cantCanchas=" + cantCanchas +
                ", horasCancha=" + horasCanchas +
                '}';
    }

    @Override
    public double calcularCosto() {
        return cantCanchas * horasCanchas * COSTO_HORA_CANCHA;
    }

    @Override
    public String getTipo() {
        return "RELAMPAGO";
    }
}
