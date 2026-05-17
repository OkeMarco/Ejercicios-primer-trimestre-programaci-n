package EjercicioRepaso2;

import java.io.FileReader;
import java.io.FileWriter;

 import java.io.FileWriter;
import java.io.IOException;

    public class ej02 {
        public static void escribirArray(String[] array) {
            try {
                FileWriter fw = new FileWriter("ej02PruebaArray.csv");
                for(int i = 0; i < array.length; i++){
                    fw.write(array[i]);
                    if(i < array.length - 1){
                        fw.write("|");
                    }
                }
                fw.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        public static void imprimirArray() {
            try {
                FileReader fr = new FileReader("ej02PruebaArray.csv");
                int c;
                String contenido = "";
                while((c = fr.read()) != -1){
                    contenido += (char) c;
                }
                fr.close();
                String[] partes = contenido.split("\\|");
                for(String parte : partes){
                    System.out.println(parte);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        public static void main(String[] args) {
            String[] array = {"Uno", "Dos", "Tres"};
            escribirArray(array);
            imprimirArray();
        }
    }
