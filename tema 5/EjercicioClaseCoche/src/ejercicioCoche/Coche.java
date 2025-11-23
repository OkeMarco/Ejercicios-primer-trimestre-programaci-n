package ejercicioCoche;

public class Coche {
    private String marca;
    private String modelo;
    private int velocidadMaxima;
    private String etiquetaEco;
   public Coche() {

    }
    public Coche(String marca, String modelo, int velocidadMaxima , String etiquetaEco) {
       this.marca = marca;
       this.modelo = modelo;
       this.velocidadMaxima = velocidadMaxima;
       this.etiquetaEco = etiquetaEco;
    }
    public Coche(String modelo, int velocidadMaxima , String etiquetaEco) {
        this.modelo = modelo;
        this.velocidadMaxima = velocidadMaxima;
        this.etiquetaEco = etiquetaEco;
    }
    public String getMarca(){
       return this.marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo(){
       return this.modelo;
    }
    public void setModelo(String modelo) {
       this.modelo = modelo;

    }
    public int getVelocidadMaxima(){
       return this.velocidadMaxima;
    }
    public void setVelocidadMaxima(int velocidadMaxima){
       this.velocidadMaxima = velocidadMaxima;
    }
    public String getEtiquetaEco(){
       return this.etiquetaEco;
    }
    public void setEtiquetaEco(String etiquetaEco) {
       this.etiquetaEco = etiquetaEco;
    }

    public void mostrarInformacion(){
       System.out.println("Datos: " + this.marca + " " + this.modelo + " " + this.etiquetaEco);
    }
    public boolean comprobarZBE(String pEtiquetaEco){
       boolean eEtiqueta = true;
       if (pEtiquetaEco.equals("O") || pEtiquetaEco.equals("ECO"))
       {
           eEtiqueta = true;
    }
       else  {
           eEtiqueta = false;
       }
       return eEtiqueta;
    }
    public int sobrepasarvlcmaxima(int eVelocidadMaxima){
       int velocidadrecomendada=120;
       int iResultado=eVelocidadMaxima-velocidadrecomendada;
       return iResultado;
    }
    public void EjemploSinStatic(){
       System.out.println("Ejemplo Sin static");
    }
    public static void EjemploConStatic(){
       System.out.println("Ejemplo Con Static");
    }
}
