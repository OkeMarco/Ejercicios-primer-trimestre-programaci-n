import java.util.Scanner;
public class Main {
    public static float funcion(){
        Scanner base=new Scanner(System.in);
        Scanner altura=new Scanner(System.in);
        System.out.println("Introduce la base");
        float Tbase=base.nextInt();
        System.out.println("Introduce la altura");
        float Taltura=altura.nextInt();
        float area=Tbase*Taltura/2;
        return area;

    }
    public static void main(String[] args) {
         float valor=funcion();
        System.out.println(valor);
    }
}
