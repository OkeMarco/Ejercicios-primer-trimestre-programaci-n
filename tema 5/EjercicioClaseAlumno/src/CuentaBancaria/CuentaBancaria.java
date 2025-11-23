package CuentaBancaria;

public class CuentaBancaria {
    private String titular;
    private double saldo;
    public CuentaBancaria(){
    }
    public CuentaBancaria(String titular, double saldo){
        this.titular=titular;
        this.saldo=0;
    }
    public String getTitular() {
        return titular;
    }
    public void setTitular(String titular) {
        this.titular = titular;
    }
    public double getSaldo() {
        return saldo;
    }
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void depositar(double cantidad){
        saldo= saldo+cantidad;
    }
    public void retirar(double cantidad){
        saldo= saldo-cantidad;
        if(
            System.out.println("Fondos insuficientes.");
        }

    }
    public void mostrarSaldo(double cantidad){
        System.out.println("Saldo actual: "+this.saldo);
    }
}
