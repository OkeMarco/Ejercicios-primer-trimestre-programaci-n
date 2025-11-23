import java.util.Scanner;
public class Main {
    public static void procedimiento(String oSaludo){
       System.out.println("Hola " + oSaludo+" eres muy muy bueno");

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String saludo=sc.nextLine();
        procedimiento(saludo);

    }
}
