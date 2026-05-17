
    import java.io.FileWriter;
import java.io.IOException;

    public class Ej01 {
        public static void main(String[] args) {
            try {
                FileWriter fw = new FileWriter("ej01NumerosNaturales.csv");
                for(int i = 1; i <= 10; i++){
                    fw.write(i + "\n");
                }
                fw.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

