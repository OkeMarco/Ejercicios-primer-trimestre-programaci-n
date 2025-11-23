package Semaforo;

public class Semaforo {
    private String color;
    public Semaforo(){

    }
    public Semaforo(String color){
        this.color=color;
    }
    public String getColor (){
        return color;
    }
    public void setColor(String color){
        this.color=color;
    }
    public String cambiarColor(String Color){
        String resultado;
        switch(color){
            case "R":
                resultado="Rojo";
                break;
            case "A":
                resultado="Amarillo";
                break;
            case "V":
                resultado="Verde";
                break;
            default:
                resultado= "Accidente";
                break;

        }
        this.color=resultado;
        return resultado;
    }
}
