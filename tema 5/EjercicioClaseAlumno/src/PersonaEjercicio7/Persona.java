package PersonaEjercicio7;

public class Persona {
    private String nombre;
    private String apellido;
    private String numeroDeIdentidad;
    private int añoDeNacimiento;

    public Persona(){

    }
    public Persona(String nombre, String apellido, String numeroDeIdentidad, int añoDeNacimiento) {
        this.nombre=nombre;
        this.apellido=apellido;
        this.numeroDeIdentidad=numeroDeIdentidad;
        this.añoDeNacimiento=añoDeNacimiento;
    }
    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    public String getApellido(){
        return apellido;
    }
    public void setApellido(String apellido){
        this.apellido=apellido;
    }
    public String getNumeroDeIdentidad(){
        return numeroDeIdentidad;
    }
    public void setNumeroDeIdentidad(String numeroDeIdentidad){
        this.numeroDeIdentidad=numeroDeIdentidad;
    }
    public int getAñoDeNacimiento(){
        return añoDeNacimiento;
    }
    public void setAñoDeNacimiento(int añoDeNacimiento){
        this.añoDeNacimiento=añoDeNacimiento;
    }
    public void mostrarInformacion(){
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Apellido: " + this.apellido);
        System.out.println("Numero de Identidad: " + this.numeroDeIdentidad);
        System.out.println("Su año de nacimiento es " + this.añoDeNacimiento);
    }
}
