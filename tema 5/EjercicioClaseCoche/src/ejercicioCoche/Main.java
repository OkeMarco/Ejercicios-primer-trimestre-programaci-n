package ejercicioCoche;

public class Main {
    public static void main(String[] args) {
        Coche objCoche1=new Coche("A4",250,"B");
        objCoche1.setMarca("Audi");
        objCoche1.mostrarInformacion();
        boolean bResultado=objCoche1.comprobarZBE(objCoche1.getEtiquetaEco());
        System.out.println("Cumple mi coche con la ZBE: " + bResultado);
        int Bresultado=objCoche1.sobrepasarvlcmaxima(objCoche1.getVelocidadMaxima());
        System.out.println("Velocidad maxima superada en "+Bresultado + "km/h");
        objCoche1.EjemploSinStatic();
        Coche.EjemploConStatic();

        Coche objCoche2=new Coche("Dacia", "Sandero", 110,"ECO");
        objCoche2.mostrarInformacion();
        boolean bResultado1=objCoche2.comprobarZBE(objCoche2.getEtiquetaEco());
        System.out.println("Cumple mi coche con la ZBE: " + bResultado1);
        int Bresultado1=objCoche2.sobrepasarvlcmaxima(objCoche2.getVelocidadMaxima());
        System.out.println("Velocidad maxima superada en "+Bresultado1 + "km/h");
}
}
