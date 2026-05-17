package WriteReader;

import java.io.FileReader;
import java.io.IOException;

public class EjemploFileReader {
    public static void main(String[] args) {
        try {
            int acumulador = 0;
            String ruta="C:\\descargas\\holamundo.txt";
            FileReader fr = new FileReader(ruta);
            int caracter =fr.read();
             while (caracter != -1) {
                //System.out.print((char) caracter);
                caracter = fr.read();
                if (caracter == 111) {
                    acumulador++;
                }

            }
            System.out.println(acumulador);
            fr.close();
        } catch (IOException e) {
            System.out.print(e.getMessage());;
        }

    }
}
