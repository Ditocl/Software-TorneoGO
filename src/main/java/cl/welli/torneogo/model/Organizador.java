package cl.welli.torneogo.model;

public class Organizador {
    String id_org;
    String nombre_org;
    String correo_org;

    public Organizador(String id, String nombre_org, String correo_org) {
        this.nombre_org = nombre_org;
        this.correo_org = setCorreo(correo_org);
    }

    private String setCorreo(String correo) {
        return correo;
    }
}
