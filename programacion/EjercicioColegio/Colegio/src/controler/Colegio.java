package controler;
import model.Alumno;

import java.util.Arrays;
import java.util.Comparator;

public class Colegio {

    //atributos

    private String nombre;
    private Alumno[] alumnos;

    //constructores     (cuando tienen dstintas firmas se llama SOBRECARGA
    public Colegio(){}

    public Colegio(String nombre){
        this.nombre= nombre;
        this.alumnos =new Alumno[5]; //hay 5 alumnos en el colegio con eto (null, null, null, null, null)
    }
    public Colegio(String nombre, int plazas){
        this.nombre=nombre;
        this.alumnos= new Alumno[plazas];  // [null*plazas
}



    //metodos (funcionalidades y getter y setter)

    //calificarAlumno

    public boolean calificarAlumno(String dni, double nota){
        Alumno encontrado = buscarAlumno(dni);
        if (encontrado != null) {
            encontrado.setNota(nota);
            return true;
        }
        return false;

    }


    //inscribirAlumno- metera en el arrayeel alumno pasado por parametros, se metera en el primer sitio disponible
    public boolean inscribirAlumno(Alumno alumno){
        for (int i = 0; i < alumnos.length; i++) {
            if(alumnos[i] ==null) {
                //TODO solo si no hay una conn el dni identico -> buscar el dni del alumno que quieres agregar
                if(buscarAlumno((alumno.getDni()) == null)){
                    alumnos[i] = alumno;
                    return true;
                }

            }
            
        }return false;
    }
    
    
    // exulsarAlumno
    public Alumno eliminarAlumno(String dni){

        if (buscarAlumno(dni) != null){
            for (int i = 0; i < alumnos.length; i++) {
                if (alumnos[i].getDni().equalsIgnoreCase(dni)){
                    alumnos[i]=null;
                    return encontrado;
                }

            }

        }return null;
    }


//ordenar notas // ordenacion natural (numericamente, alfabeticamente)
    public void ordenarNotas() {

        Arrays.sort(alumnos, new Comparator<Alumno>() {
            @Override
            public int compare(Alumno alu1,Alumno alu2) {
                // 1 ordenacion ascendente
                //-1 descendiente
                //0 no hace nada
                if (alu1 != null && alu2 != null){
                    if (alu1.getNota()>alu2.getNota())
                        return 1;
                    else if (alu1.getNota()<alu2.getNota()){
                        return -1;

                    }
                }
                return 0;
            }


        });
    for (Alumno item : alumnos){
        item.mostrarDatos();

    }


    }

    //buscarAlumno -> buscar allumno con un dni  concreto
    public Alumno buscarAlumno(String dni){


        for(Alumno item : alumnos){
            if(item!=null && item.getDni().equalsIgnoreCase(dni)){
                return item;
            }
        }return null;
    }





    //mostrarAlumnos. mostrara los datos de los alumnos matriculados
    public void mostrarAlumno(){
        for(Alumno item : alumnos){
            if(item!=null){
                item.mostrarDatos();
            }

        }

    }







    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Alumno[] getAlumnos() {
        return alumnos;
    }

    public void setAlumnos(Alumno[] alumnos) {
        this.alumnos = alumnos;
    }
}
