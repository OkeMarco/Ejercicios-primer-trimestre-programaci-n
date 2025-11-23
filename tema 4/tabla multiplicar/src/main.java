import java.util.Scanner;
public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System .out.println("Dime un numero");
        int num=sc.nextInt();
        int tabla=0;
        for(int i=1;i<=10;i++)
        {
            tabla=num*i;
            System.out.println(tabla);
        }



    }
}
