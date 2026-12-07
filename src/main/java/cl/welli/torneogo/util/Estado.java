package cl.welli.torneogo.util;

public enum Estado {
    PLANIFICADO("Planificado"),
    INSCRIPCIONES_ABIERTAS("Inscripciones Abiertas"),
    EN_CURSO( "En curso"),
    FINALIZADO( "Finalizado");

    private final String descripcion;

    Estado(String descripcion) {
        this.descripcion = descripcion;
    }

    public static String getDescripcion(int index) {
        return values()[index-1].descripcion;
    }
}
