import java.util.Scanner;
public class Main {
    public static void procedimiento(int oTabla, int oNumero, int oi){
        System.out.println(oNumero +"x" + oi +"="+oTabla);
    }
    public static void main(String[] args) {
        Scanner numero=new Scanner(System.in);
        System.out.println("Ingrese el numero que quiera multiplicar:");
        int eNumero=numero.nextInt();
        int tabla=0;
        for(int i=1;i<=10;i++){
            tabla=eNumero*i;
            procedimiento(tabla,eNumero,i);
        }

    }
}
