package Rectangulo;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner ancho= new Scanner(System.in);
        Scanner alto= new Scanner(System.in);
        Rectangulo ejemplo= new Rectangulo(ancho.nextInt(),alto.nextInt());
        ejemplo.mostrarDimensiones();
    }
}

