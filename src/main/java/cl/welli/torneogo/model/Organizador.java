package cl.welli.torneogo.model;

public class Organizador {
    String id_org;
    String nombre_org;
    String correo_org;
    String clave;

    public Organizador(String id, String nombre_org, String correo_org, String clave) {

        this.nombre_org = nombre_org;
        this.correo_org = setCorreo(correo_org);
        this.clave = clave;
    }

    public String getClave(){
        return this.clave;
    }

    public String getId_org() {
        return id_org;
    }

    private String setCorreo(String correo) {
        return correo;
    }
}
