package Cafetera;

public class Cafetera {
    private int capacidadMaxima;
    private int capacidadActual;

    public Cafetera(){

    }

    public Cafetera(int capacidadMaxima, int capacidadActual){
        this.capacidadMaxima=capacidadMaxima;
        this.capacidadActual=capacidadActual;
    }
    public int getCapacidadmaxima(){
        return capacidadMaxima;
    }
    public void  setCapacidadmaxima(int capacidadMaxima){
        this.capacidadMaxima=capacidadMaxima;
    }
    public int getCapacidadActual(){
        return capacidadActual;
    }
    public void setCapacidadActual(int capacidadActual){
        this.capacidadActual=capacidadActual;
    }
    public void rellenarCafe(int pCantidad){
        if (pCantidad + this.capacidadActual > this.capacidadMaxima){
            System.out.println("Nos hemos pasado ");
        }
        else{
            this.capacidadActual=this.capacidadActual+pCantidad;
            System.out.println("Se ha rellenado la cafetera con " + pCantidad + " ml");
            System.out.println("La capacidad actual es: " + this.capacidadActual + " ml");
        }
    }
}
