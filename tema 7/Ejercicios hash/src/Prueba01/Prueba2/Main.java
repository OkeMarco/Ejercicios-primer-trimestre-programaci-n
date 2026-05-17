package Prueba2;


    import java.util.HashSet;
    import java.util.Iterator;

public class Main {
        public static void main(String[] args) {
            HashSet<String> obHashSet = new HashSet<String>();
            obHashSet.add("Lunes");
            obHashSet.add("Martes");

       //     Iterator<String> objIterator= obHashSet.iterator();
        //    while (objIterator.hasNext()){
         //       System.out.println(objIterator.next());
          //  }
            
            for(String ejemplo: obHashSet){
                System.out.println(ejemplo);
            }
        }
}
