package EjerciciosRepasoFicheros;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Ejercicio1 {
    public static void main(String[] args) {
        String[] array1= {"Aranjuez", "Valdemoro", "Chinchon", "Villaconejos", "Noblejas"};
        String[] array2= {"28300", "28480", "28370", "28360", "28450"};
        int contador=1;
        try{

            String ruta= "c://descargas//codigosPostales.txt";
            FileWriter fw= new FileWriter(ruta);
            BufferedWriter bw= new BufferedWriter(fw);
            for(int i=0; i<array1.length; i++){
                for(int j=0; j<array2.length; j++){
                        bw.write(array1[i]+ " | " + array2[i] + " | " + contador);
                        bw.newLine();
                    contador++;
                }

            }
            bw.close();



        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}
