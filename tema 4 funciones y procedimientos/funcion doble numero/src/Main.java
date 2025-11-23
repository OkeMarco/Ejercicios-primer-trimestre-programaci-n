import java.util.Scanner;
public class Main {
    public static int funcion(int vnum){
        int doble= vnum*2;
        return doble;
    }
    public static void main(String[] args) {
        Scanner num= new Scanner(System.in);
        System.out.println("Ingrese un numero");
        int doble= funcion(num.nextInt());
        System.out.println(doble);
    }
}
