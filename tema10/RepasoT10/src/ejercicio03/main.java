package ejercicio03;

import java.io.File;
import java.io.IOException;

public class main {
    public static void main(String[] args) {
        try{
            String rutaDirectorio = "C://descargas//";
            File ruta= new File(rutaDirectorio);
            File[] files = ruta.listFiles();
            Double tamano= 0.0;
            for(File file : files){
                if(file.exists()){
                    tamano= file.length()/1024.0;
                    System.out.println(file.getName() + "   "+ file.getAbsolutePath() + "  " + tamano + "Kb");

                }
            }

    }catch(Exception e){
        System.out.println(e.getMessage());}
    }
}
