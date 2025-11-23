import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner nota1 = new Scanner(System.in);
        Scanner nota2 = new Scanner(System.in);
        Scanner nota3 = new Scanner(System.in);
        Scanner nota4 = new Scanner(System.in);
        Scanner nota5 = new Scanner(System.in);
        System.out.println("Introduzca su nota 1: ");
        float n1 = nota1.nextInt();
        System.out.println("Vuelva a hacerlo: ");
        float n2 = nota2.nextInt();
        System.out.println("Otra vez: ");
        float n3 = nota3.nextInt();
        System.out.println("De nuevo: ");
        float n4 = nota4.nextInt();
        System.out.println("Una vez mas: ");
        float n5 = nota5.nextInt();
        float media = (n1 + n2 + n3 + n4 + n5) / 5;
        System.out.println(media);
    }
}
