import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce una contraseña");
        String N=sc.nextLine();
        String contraseña= "admin123";
        if(N.equals("admin123")){
            System.out.println("Acceso concedido");
        }
        else{
            System.out.println("Acceso denegado");


        }

    }
}
