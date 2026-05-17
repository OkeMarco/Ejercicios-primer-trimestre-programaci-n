package ClaseFile;

import java.io.File;

public class PruebaArrayFicheros {
    public static void main(String[] args) {
        File objFile1= new File("C:\\descargas");

        File[] files = objFile1.listFiles();
        for (int i = 0; i < files.length; i++) {
            System.out.println(files[i].getName());
        }

        for(File f:files){
            System.out.println(f.getName()+ "......"+ f.getAbsolutePath());
        }
    }
}
