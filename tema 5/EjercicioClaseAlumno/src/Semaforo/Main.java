package Semaforo;

public class Main {
    public static void main(String[] args) {
        // 1º instanciar objeto
Semaforo objSemaforo=new Semaforo();
// 2º asignar valores a mis atributos
objSemaforo.setColor("R");
System.out.println(objSemaforo.getColor());
String colorNuevo= objSemaforo.cambiarColor(objSemaforo.getColor());
System.out.println(colorNuevo);

    }
}
