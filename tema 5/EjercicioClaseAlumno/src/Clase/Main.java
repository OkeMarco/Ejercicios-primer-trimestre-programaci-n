package Clase;

public class Main {
    public static void main(String[] args) {
    Alumno alumno = new Alumno("Nyom", 3);
    alumno.mostrarinfo();
    boolean resultado=
            alumno.verificarNota();
    System.out.println("Es aprobado : " + resultado);
    }
}
