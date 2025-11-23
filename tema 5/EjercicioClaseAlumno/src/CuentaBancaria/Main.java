package CuentaBancaria;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner pTitular = new Scanner(System.in);
        Scanner pSaldo= new Scanner(System.in);
        Scanner pCantidad= new Scanner(System.in);
        CuentaBancaria cuenta1= new CuentaBancaria(pTitular.nextLine(), pSaldo.nextDouble());
        cuenta1.depositar(pCantidad.nextDouble());
        System.out.println("-----------------------------------");
        cuenta1.retirar(pCantidad.nextDouble());
        System.out.println("-----------------------------------");
        cuenta1.mostrarSaldo(pSaldo.nextDouble());
    }
}
