package Ejercicio2;

import Ejercicio1.Usuario;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
public class main2 {
    public static void main(String[] args) {
        String ruta="C:\\descargas\\codigosPostales.txt";
        String [] arraylinea= new String[3];
        String [] arrayCodigoPostal= new String[25];
        int contador=0;
        Integer SumaMedia=0;
        try{
            FileReader fr= new FileReader(ruta);
            BufferedReader br= new BufferedReader(fr);
            String linea= br.readLine();

            while(linea!=null){
//                System.out.println(linea);
                 arraylinea= linea.split("\\|");
                linea= br.readLine();
                // System.out.println(arraylinea[1]);
                arrayCodigoPostal[contador]= arraylinea[1];
                contador++;

            }
            for(String resultado:arrayCodigoPostal){
                SumaMedia= SumaMedia + Integer.parseInt(resultado);
            }

            System.out.println(Arrays.toString(arrayCodigoPostal));
             System.out.println("Media de codigos totales: " + SumaMedia/contador);
            br.close();

        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }
}
