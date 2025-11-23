package Rectangulo;

public class Rectangulo {
    private int ancho;
    private int alto;
    public Rectangulo(){

    }
    public Rectangulo(int ancho, int alto){
        this.ancho=ancho;
        this.alto=alto;
    }
    public int getAncho(){
        return ancho;
    }
    public void setAncho(int ancho){
        this.ancho=ancho;
    }
    public int getAlto(){
        return alto;
    }
    public void setAlto(int alto){
        this.alto=alto;
    }
    public int calcularArea(){
        int calculo=this.ancho*this.alto;
        return calculo;
    }
    public int calcularPerimetro(){
        int perimetro=2*this.ancho+this.alto*2;
        return perimetro;
    }
    public void mostrarDimensiones(){
        System.out.println("El area del rectangulo es: "+calcularArea());
        System.out.println("El perimetro del rectangulo es: "+ calcularPerimetro());
    }

}
