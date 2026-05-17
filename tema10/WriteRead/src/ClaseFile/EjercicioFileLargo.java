package ClaseFile;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
public class EjercicioFileLargo {
    public static void main(String[] args) {
        String rutaDirectorio = "C://descargas//";
        File f = new File(rutaDirectorio);
        for (int i=1; i<=5;i++) {
            File carpeta = new File(rutaDirectorio, "carpeta"+ i);
            carpeta.mkdir();

            for (int j=1; j<=5;j++) {
                File subcarpeta = new File(carpeta, "subcarpeta"+j);
                subcarpeta.mkdir();
                for (int k=1; k<=5; k++) {
                    File csv = new File(subcarpeta, "fichero"+k+ ".txt");
                    try {
                        csv.createNewFile();
                    }catch (IOException e) {
                        System.err.println("Error al crear el fichero" + csv.getAbsolutePath());
                    }
                }
            }
        }

        recorrerDirectorio(f);

    }
    public static void recorrerDirectorio(File f) {
        File [] elementos= f.listFiles();

        for(File x: elementos){
            System.out.println("Nombre del fichero: " + x.getName()+ "Tamanio: " + x.length() + "Bytes");
            System.out.println();

            if(f.isDirectory()){
                recorrerDirectorio(x);
            }
        }
    }
}

