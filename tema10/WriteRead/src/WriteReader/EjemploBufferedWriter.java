package WriteReader;


    import java.io.*;

public class EjemploBufferedWriter {
        public static void main(String[] args) {
            String ruta="C:\\descargas\\Ejemplo1.txt";
            try {
//                FileWriter fw = new FileWriter("C:\\descargas\\Ejemplo12.txt");
                FileWriter fw = new FileWriter(ruta, false);
                BufferedWriter bw = new BufferedWriter(fw);
                bw.write("Línea 1");
                bw.newLine(); // Agrega un salto de línea
                bw.newLine(); // Agrega un salto de línea
                bw.write("Línea 2");
                bw.close();
            } catch (IOException e) {
                System.out.print(e.getMessage());
            }
            try {
                FileReader fr = new FileReader(ruta);
                BufferedReader br = new BufferedReader(fr);
                String linea = br.readLine();
                while (linea != null) {
                    System.out.println(linea);
                    linea = br.readLine();
                }
                br.close();
            } catch (IOException e) {
                System.out.print(e.getMessage());
            }
        }
}


