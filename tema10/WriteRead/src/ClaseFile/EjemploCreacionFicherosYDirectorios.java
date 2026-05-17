package ClaseFile;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
public class EjemploCreacionFicherosYDirectorios {
    public static void main(String[] args) {
        String rutaDirectorio = "C://descargas//";

            for (int i=1; i<=5;i++) {
                File carpeta = new File(rutaDirectorio, "carpeta"+ i);
                carpeta.mkdir();

                for (int j=1; j<=5;j++) {
                    File subcarpeta = new File(rutaDirectorio, "subcarpeta"+j);
                    subcarpeta.mkdir();
                    for (int k=1; k<=5; k++) {
                        File csv = new File(rutaDirectorio, "subsubcarpeta"+k);
                        try {
                            csv.createNewFile();
                        }catch (IOException e) {
                            System.err.println("Error al crear el fichero" + csv.getAbsolutePath());
                        }
                    }
                }
            }

    }
}
