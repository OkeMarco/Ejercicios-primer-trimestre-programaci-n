import java.util.Scanner;
public class main {
    public static void main(String[] args) {
    int contador=0;
    for(int i=1;i<=10;i++){
        Scanner numero=new Scanner(System.in);
        System.out.println("Introduce un numero");
        int num=numero.nextInt();
        if(num<=0){
        contador=contador+1;
        System.out.println("Su numero es negativo, contador: "+contador);
        }

    }
        System.out.println("Cantidad de numeros negativos: "+contador);
    }
}
