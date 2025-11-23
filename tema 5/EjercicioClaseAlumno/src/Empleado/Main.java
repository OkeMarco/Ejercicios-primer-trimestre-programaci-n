package Empleado;

public class Main {
    public static void main(String[] args) {
        Empleado obj1=new Empleado("Juan", 2340);
        obj1.mostrarDatos();
        double porcentaje= 0.20;
        System.out.println("-----------------------------");
        obj1.aplicarIncremento(porcentaje);


    }
}
