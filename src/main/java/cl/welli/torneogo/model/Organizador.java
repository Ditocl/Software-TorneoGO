package cl.welli.torneogo.model;

public class Organizador {
    String id_org;
    String nombre_org;
    String correo_org;
    String clave_org;

    public Organizador(String id_org, String nombre_org, String correo_org, String clave_org) {
        this.id_org = id_org;
        this.nombre_org = nombre_org;
        this.correo_org = correo_org;
        this.clave_org = clave_org;
    }

    public String getClave_org() {
        return clave_org;
    }

    public String getCorreo_org() {
        return correo_org;
    }

    public String getNombre_org() {
        return nombre_org;
    }

    public String getId_org() {
        return id_org;
    }
}
