package Prueba04;

import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        //TreeSet<String> objTreeSet = new TreeSet<>();
        //objTreeSet.add("Lunes");
        //objTreeSet.add("Jueves");
        //objTreeSet.add("Jueves");
        //objTreeSet.add("Martes");
        //objTreeSet.add("Miercoles");
        //System.out.println(objTreeSet);
        TreeSet<Integer> objHashset = new TreeSet<>();
        objHashset.add(1);
        objHashset.add(2);
        objHashset.add(3);
        objHashset.add(4);

        TreeSet<Integer> objHashset2 = new TreeSet<>();
        objHashset2.add(8);
        objHashset2.add(7);
        objHashset2.add(6);
        objHashset2.add(5);

        //System.out.println(objHashset.last());

        //System.out.println(objHashset.first());

        //System.out.println(objHashset.floor(5));

        //System.out.println(objHashset.ceiling(2));

        System.out.println(objHashset);
        System.out.println(objHashset2);
        objHashset.addAll(objHashset2);
        System.out.println(objHashset);
        objHashset.removeAll(objHashset2);
        System.out.println(objHashset);



    }
}
