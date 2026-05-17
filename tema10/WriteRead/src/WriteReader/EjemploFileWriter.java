package WriteReader;

import java.io.FileWriter;
import java.io.IOException;
public class EjemploFileWriter {
    public static void main(String[] args) {
        try {
            // se puede hacer esto
            //ruta="C:\\descargas\\holamundo.txt" asi puedo hacer el FileWriter mas facil
//            FileWriter fw = new FileWriter("C:\\descargas\\holamundo.txt"); (crear fichero)
            FileWriter fw = new FileWriter("C:\\descargas\\holamundo.txt",true); //(sobreescribir)
            fw.write("¡Hola, mundo!");
            fw.close();
        } catch (IOException e) {
            System.out.print(e.getMessage());
        }
    }
}