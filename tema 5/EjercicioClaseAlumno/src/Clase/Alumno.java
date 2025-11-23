package Clase;

public class Alumno {
    private String nombre;
    private int nota;

    public Alumno(){

    }

    public Alumno(String nombre, int nota){
        this.nombre= nombre;
        this.nota=nota;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    public int getNota(){
        return nota;
    }
    public void setNota(int nota){
        this.nota=nota;
    }
    public void mostrarinfo(){
        System.out.println("Nombre: "+this.nombre);
        System.out.println("Nota: "+this.nota);
    }
    public boolean verificarNota(){
        boolean aprobado=true;
        if(nota>=5){
            aprobado=true;
        }
        else{
            aprobado=false;

    }
        return aprobado;
    }

}
