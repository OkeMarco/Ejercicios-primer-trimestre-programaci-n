package Persona;

public class Persona {
    private String nombre;
    private int edad;

    public Persona(){

    }
    public Persona(String nombre, int edad){
        this.nombre=nombre;
        this.edad=edad;
    }
    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    public int getEdad(){
        return edad;
    }
    public void setEdad(int edad) {
        this.edad=edad;
    }
    public boolean esMayorDeEdad(){
        boolean mayoriaDeEdad=true;
        if(edad>18){
            mayoriaDeEdad=true;
        }
        else{
            mayoriaDeEdad=false;
        }
        return mayoriaDeEdad;
    }
    public void mostrarInformacion(){
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Edad: " + this.edad);
        System.out.println("Mayor edad: " + this.esMayorDeEdad());
    }

}
