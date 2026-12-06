package cl.welli.torneogo.model;

import java.sql.Date;
import java.sql.Time;
import java.time.LocalTime;

public abstract class Torneo {
    String id;
    String nombre;
    Date fechaInicio;
    String organizador;
    int estado;
    int categoria;

    protected Torneo(String id, String nombre, Date fechaInicio, String organizador, int estado, int categoria) {
        this.id = id;
        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
        this.organizador = organizador;
        this.estado = estado;
        this.categoria = categoria;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        if (fechaInicio.before(Time.valueOf(LocalTime.now()))) {
            throw new IllegalArgumentException("La fecha debe ser posterior a hoy");
        }
    }

    public String getOrganizador() {
        return organizador;
    }

    public void setOrganizador(String organizador) {
        this.organizador = organizador;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public int getCategoria() {
        return categoria;
    }

    public void setCategoria(int categoria) {
        this.categoria = categoria;
    }

    public abstract double calcularCosto();
    public abstract String getTipo();

    public boolean perteneceA(Organizador o) {
        return this.organizador.equals(o.id_org);
    }
}
