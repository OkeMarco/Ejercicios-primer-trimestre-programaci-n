package Ejercicio3;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ObjectMapper mapper = new ObjectMapper();
        String ruta="C:\\descargas\\codigosPostales.txt";
        String rutaJSON="C:\\descargas\\codigosPostales.json";
        String [] arraylinea= new String[3];
        ArrayList<Poblacion> arrayList= new ArrayList<Poblacion>();
        try{

        FileReader fr=new FileReader(ruta);
        BufferedReader br=new BufferedReader(fr);
        String linea= br.readLine();
        while(linea!=null){
        arraylinea=linea.split("\\|");
        arrayList.add(new Poblacion(arraylinea[0],arraylinea[1],(arraylinea[2])));
        linea= br.readLine();
        }
        br.close();

            System.out.println(arrayList);
            mapper.writeValue(new File(rutaJSON), arrayList);
        }catch(IOException e){
            System.out.println(e.getMessage());
        }

    }
}
