package PersonaEjercicio7;

public class Main {
    public static void main(String[] args){
        Persona persona1 = new Persona("Nyom", "Romeo", "44444444T", 1978 );
        Persona persona2= new Persona("Eteki", "Yan", "73377328H" , 1990);
        persona1.mostrarInformacion();
        System.out.println("-----------------------------------");
        persona2.mostrarInformacion();
    }

}
