package ClaseFile;
import java.io.File;
public class EjemploFile{
    public static void main(String[] args) {
// Ruta del archivo o directorio a verificar
        String filePath = "c://descargas//holamundo.txt";// Cambiar según sea necesario
// Crear un objeto File
        File file = new File(filePath);
// Verificar si el archivo o directorio existe
        if (file.exists()) {
            System.out.println("El archivo/directorio existe.");
// Verificar si es un archivo
            if (file.isFile()) {
                System.out.println("Es un archivo.");
                System.out.println("Tamaño: " + file.length() + " bytes" + "Nombre: " + file.getName() + "Ultima modificacion" + file.lastModified());
            }
// Verificar si es un directorio
            if (file.isDirectory()) {
                System.out.println("Es un directorio.");
            }
        } else {
            System.out.println("El archivo/directorio no existe.");
        }
    }
}