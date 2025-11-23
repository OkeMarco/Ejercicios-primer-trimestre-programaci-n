package Empleado;

public class Empleado {
    private String nombre;
    private double sueldo;

    public Empleado(){

    }
    public Empleado(String nombre, double sueldo) {
        this.nombre = nombre;
        this.sueldo = sueldo;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void aplicarIncremento(double porcentaje){
        double incremento= sueldo* porcentaje;
        double valorFinal= sueldo+incremento;
        System.out.println("El sueldo tras el aumento del empleado es: "+valorFinal);
    }
    public void mostrarDatos(){
        System.out.println("El nombre del empleado es: "+nombre);
        System.out.println("Sueldo actual del empleado es: "+sueldo);
    }
}
