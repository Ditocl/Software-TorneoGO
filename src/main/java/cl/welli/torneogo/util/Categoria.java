package cl.welli.torneogo.util;

public enum Categoria {
    JUVENIL("Juvenil"),
    ADULTO("Adulto"),
    SENIOR( "Senior");

    private final String descripcion;

    Categoria(String descripcion) {
        this.descripcion = descripcion;
    }

    public static String getDescripcion(int index) {
        return values()[index-1].descripcion;
    }

    @Override
    public String toString() {
        return descripcion;
    }
}
