package ejercicio02;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Arrays;

public class main {
    public static void main(String[] args) {
        String [] arrayLineas=new String[3];
        String [] arrayId=new String[15];
        String [] arrayNombre=new String[15];
        String [] arrayEdad=new String[15];
        int contador=0;

        try{
            String ruta= "C://descargas//Ejemplo01.txt";
            FileReader fr=new FileReader(ruta);
            BufferedReader br=new BufferedReader(fr);
           String linea=br.readLine();
           while (linea!=null){
               arrayLineas=linea.split("\\|");
               arrayId[contador]=arrayLineas[0];
               arrayNombre[contador]=arrayLineas[1];
               arrayEdad[contador]=arrayLineas[2];
               contador++;
               linea=br.readLine();
           }
           br.close();
            System.out.println("Datos del id " + Arrays.toString(arrayId) );
            System.out.println("Datos del nombre "+ Arrays.toString(arrayNombre));
            System.out.println("Datos del edad "+ Arrays.toString(arrayEdad));

            Integer suma=0;
            for(String resultado: arrayEdad){
                suma=suma+Integer.parseInt(resultado.trim());
            }
            System.out.println(suma);


    }catch(Exception e){
        System.out.println(e);}
    }
}

// while((linea=br.readLine())!=null){
//        System.out.println(linea);
//
//            }