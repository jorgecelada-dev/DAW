package ejercicio2;


public class Contador {
    private int cont;

    /* 1. atributos(propiedadesy variables de estado
    2. metodos constructores
    3.metodos getters y setters
    4.metodos de negocio/comportamiento
    5.
     */


    public Contador(){


    }


    public Contador(int cont){
        if (cont<0){
            this.cont = 0;

        }else{
            this.cont = cont;
        }

    }
    public Contador (Contador c){
        this.cont = c.cont;

    }
    public int getCont(){      //metodoGetter
        return cont;

    }
    public void setCont(int cont){        //metodo setter
        if (cont<0){
            this.cont = 0;
        }else {
            this.cont = cont;
        }

    }
    public void incrementar(){
        this.cont=this.cont+1; //this.cont++
    }
    public void decrementar (){
        this.cont--;
        if(this.cont<0){
            this.cont=0;

        }

    }
}
