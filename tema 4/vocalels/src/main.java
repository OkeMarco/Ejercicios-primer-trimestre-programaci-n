import java.util.Scanner;
public class main {
    public static void main(String[] args) {
        Scanner cadena= new Scanner(System.in);
        System.out.println("Introduce un caracter");
        char letra= cadena.next().charAt(0);
        switch (letra) {
            case 'a','e','i','o','u':
                System.out.println("VOCAL");
                break;
            case ''
                System.out.println("Se cierra");
                break;
            default:
                System.out.println("CONSONANTE");
                break;
        }





    }
}
