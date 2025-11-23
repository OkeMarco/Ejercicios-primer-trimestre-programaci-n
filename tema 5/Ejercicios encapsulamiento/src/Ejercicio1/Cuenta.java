package Ejercicio1;

public class Cuenta {
    private double saldo;
    public Cuenta(){

    }
    public Cuenta(double saldo){
        this.saldo = saldo;
    }
    public double getSaldo(){
        return saldo;
    }
    public void setSaldo(double saldo){
        this.saldo = saldo;
    }
}
