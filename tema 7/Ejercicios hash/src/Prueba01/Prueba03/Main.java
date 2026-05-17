package Prueba03;

import java.util.LinkedHashSet;

public class Main {
    public static void main(String[] args) {
        LinkedHashSet<String> objHashset = new LinkedHashSet<String>();
        objHashset.add("Lunes");
        objHashset.add("Martes");
        objHashset.add("Miercoles");
        objHashset.add("Jueves");
        System.out.println(objHashset);
        objHashset.remove("Lunes");
        System.out.println(objHashset);
        System.out.println(objHashset.contains("Jueves"));

    }
}
