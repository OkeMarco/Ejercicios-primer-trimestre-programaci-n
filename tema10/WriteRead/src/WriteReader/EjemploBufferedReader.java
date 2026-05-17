package WriteReader;

    import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
    public class EjemploBufferedReader {
        public static void main(String[] args) {
            try {
                String ruta="C:\\descargas\\Ejemplo1.txt";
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

