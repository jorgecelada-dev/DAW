package util;

public enum Posiciones {

    POR("portero", "alta"), DEF("defensa", "baja"), MED("centrocampista", "media"), DEL("delantero", "alta");             //dime los valores que tiene este array/enum: ;

    private String nombre;
    private String incidencia;

    //constructores

    private Posiciones(String nombre, String incidencia){
        this.nombre = nombre;
        this.incidencia = incidencia;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getIncidencia() {
        return incidencia;
    }

    public void setIncidencia(String incidencia) {
        this.incidencia = incidencia;
    }
}
