package Persona;

public class Main {
    public static void main(String[] args) {
        Persona persona = new Persona("Juanita", 17);
        persona.mostrarInformacion();
        System.out.println("separacion");
        persona.setEdad(40);
        persona.mostrarInformacion();

    }
}
