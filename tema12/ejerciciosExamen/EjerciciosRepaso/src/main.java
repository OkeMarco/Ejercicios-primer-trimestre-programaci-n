import MODEL.Libros;
import REPOSITORY.LibrosDAO;

import java.util.ArrayList;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        LibrosDAO dao = new LibrosDAO();
        dao.crearTabla();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("1. Añadir libro");
            System.out.println("2. Listar libros");
            System.out.println("3. Actualizar año");
            System.out.println("4. Eliminar libro");
            System.out.println("0. Salir");
            opcion = sc.nextInt();

            switch(opcion){
                case 1:
                    System.out.println("Título: ");
                    String titulo = sc.next();
                    System.out.println("Autor: ");
                    String autor = sc.next();
                    System.out.println("Año: ");
                    int anio = sc.nextInt();
                    dao.insertarLibro(titulo, autor, anio);
                    break;
                case 2:
                    ArrayList<Libros> lista = dao.listarLibros();
                    for(Libros l : lista){
                        System.out.println(l.getTitulo() + " " + l.getAutor() + " " + l.getAnio());
                    }
                    break;
                case 3:
                    System.out.println("Título: ");
                    String tituloAct = sc.next();
                    System.out.println("Nuevo año: ");
                    int anioAct = sc.nextInt();
                    dao.actualizarLibro(tituloAct, anioAct);
                    break;
                case 4:
                    System.out.println("Título a eliminar: ");
                    String tituloElim = sc.next();
                    dao.eliminarLibro(tituloElim);
                    break;
            }
        } while(opcion != 0);
    }
}
