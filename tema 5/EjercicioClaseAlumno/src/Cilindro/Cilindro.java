package Cilindro;

public class Cilindro {
    private double radio;
    private double altura;
    public Cilindro(){

    }
    public Cilindro(double radio, double altura){
        this.radio = radio;
        this.altura = altura;
    }
    public double getRadio() {
        return radio;
    }
    public void setRadio(double radio){
        this.radio=radio;
    }
    public double getAltura() {
        return altura;
    }
    public void setAltura(double altura){
        this.altura=altura;
    }

    public double calcularVolumen(){
        double volumen= 3.14* radio*2 * altura;
        return volumen;
    }
    public double calcularAreaLateral(){
        double areaLateral= 2* 3.14* radio * altura;
        return areaLateral;
    }
    public void mostrarMedidas(){
      System.out.println("El radio es: "+this.radio);
      System.out.println("El altura es: "+this.altura);
      System.out.println("El areaLateral es: "+calcularAreaLateral());
      System.out.println("El volumen es: "+calcularVolumen());
    }
}




