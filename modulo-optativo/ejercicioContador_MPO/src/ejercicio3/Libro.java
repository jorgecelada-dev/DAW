package ejercicio3;

public class Libro {
    private String titulo;
    private String autor;
    private int ejemplares;   // los que tengo en stock
    private int prestados;   // los prestados



    //constructor por defecto:

    public Libro(){


    }
    public Libro(String titulo, String autor, int ejemplares, int prestados){
        this.autor = autor;
        this.titulo = titulo;
        this.ejemplares = ejemplares;
        this.prestados= prestados;


    }

    public String getTitulo(){
        this.titulo= titulo;

    }
    public String getAutor(){
        this.autor= autor;

    }
    public String getEjemplares(){
        this.autor= autor;

    }
    public String getPrestados(){
        this.prestados= prestados;

    }




    public void setTitulo(){
        this.titulo = titulo;
    }
    public void setAutor(){
        this.autor = autor;
    }
    public void setEjemplares(){
        this.ejemplares = ejemplares;
    }
    public void setPrestados(){
        this.prestados = prestados;
    }





    public boolean prestamo(){
        boolean resultado = true;
        if(prestados < ejemplares){
            prestados++;
        }else{
            resultado = false;
        }
        return resultado;
    }
    public boolean devolucion(){
        boolean resultado = true;
        if(prestados != 0){
            prestados--;
        }else{
            resultado = false;
        }
        return resultado;
    }
    @Override
    public String toString(){
        return "titulo" + this.titulo; "autor" + this.autor, "ejemplares" + this.ejemplares, "prestados" + this.prestados;
    }


}
