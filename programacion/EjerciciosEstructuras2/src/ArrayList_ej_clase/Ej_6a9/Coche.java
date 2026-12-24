package ArrayList_ej_clase.Ej_6a9;

public class Coche {
    private String marca;
    private String modelo;
    private int caballos;
    private String matricula;


    public Coche(String marca,  String modelo, int caballos, String matricula){
        this.marca = marca;
        this.modelo = modelo;
        this.caballos = caballos;
        this.matricula =matricula;


    }


    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getCaballos() {
        return caballos;
    }

    public void setCaballos(int caballos) {
        this.caballos = caballos;
    }
}
