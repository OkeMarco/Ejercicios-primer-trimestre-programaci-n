package EjerciciosFicheros;
import java.io.IOException;
import java.sql.SQLOutput;
import java.util.Scanner;
import java.io.File;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce una ruta: ");
        String ruta = sc.nextLine();
        File f = new File(ruta);
        if (f.exists() && f.isDirectory()) {

        }
    }
}
