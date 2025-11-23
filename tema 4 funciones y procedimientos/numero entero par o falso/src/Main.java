import java.util.Scanner;
public class Main {
    public static int funcion(){
        Scanner numero = new Scanner(System.in);
        int num = numero.nextInt();

        if (num%2==0){
            System.out.println("Verdadero");
        }
        else{
            System.out.println("Falso");
        }
        return num;

    }
    public static void main(String[] args) {
        int numero=funcion();
        System.out.println(numero);

    }
}
