package Serializacion_Des;

import java.io.*;
public class EjemploSerializacion {
    public static void main(String[] args) {
// Objeto a serializar
        Persona persona = new Persona("Juan", 30);
// Serialización
        try {
            FileOutputStream fos = new FileOutputStream("C:\\descargas\\persona.ser");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(persona);
            System.out.println("Objeto serializado.");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
// Deserialización
        try
        {
            FileInputStream fis = new FileInputStream("C:\\descargas\\persona.ser");
            ObjectInputStream ois = new ObjectInputStream(fis);
            Persona personaDeserializada = (Persona) ois.readObject();
            System.out.println("Objeto deserializado: " + personaDeserializada);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}