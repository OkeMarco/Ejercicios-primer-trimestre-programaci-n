import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        System.out.print("Introduce un numero: ");
        Scanner num= new Scanner(System.in);
        int numero= num.nextInt();
        int n=1;
        int resultado=1;
        while(n<=numero){
           resultado =resultado*n;
           n++;
        }
        System.out.println(+resultado);

    }
}
