package Ejercicio2;

public class Alumno {
    private double nota;

    public Alumno(){

    }

    public Alumno(double nota){
        this.nota=nota;
    }
    public double getNota() {
        return nota;
    }
    public void setNota(double nota) {
        if (nota>0 && nota<=10){
            this.nota=nota;
            System.out.println("Validada");
        }
        else{
            System.out.println("Nota no valida");
        }

    }

}
