package Libro;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner pTitulo = new Scanner(System.in);
        Scanner pAutor= new Scanner(System.in);
        Scanner pPrestado= new Scanner(System.in);
        Libro libro1= new Libro(pTitulo.nextLine(), pAutor.nextLine(), pPrestado.hasNext());

        libro1.estado();
    }
}
