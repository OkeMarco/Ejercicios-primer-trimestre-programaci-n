import java.io.BufferedWriter;
import java.io.FileWriter;

public class Main {
    public static void main(String[] args) {
        String [] arrayNombre= {"A","B","C","D","E","F","G","H","I","J","K","L","M","N","O"};
        int [] arrayEdad={20,34,19,37,44,26,54,42,18,21,30,17,70,80,64};
        String id= "";

        try{
           String ruta= "C://descargas//Ejemplo01.txt";
            FileWriter fw = new FileWriter(ruta,false);
            BufferedWriter bw = new BufferedWriter(fw);

            for(int i=0;i<arrayNombre.length;i++){
                    if(i<9){
                        id= "0"+ (i+1);
                    }else{
                        id="" + (i+1);
                    }

                    bw.write(id + " | " + arrayNombre[i]+ " | " + arrayEdad[i]);
                    bw.newLine();
            }

            bw.close();
        }catch(Exception e){
           System.out.println(e.getMessage());
        }
    }
}
