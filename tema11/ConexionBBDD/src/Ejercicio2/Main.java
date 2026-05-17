package Ejercicio2;




import java.util.List;
import java.util.Scanner;

    public class Main {

        public static void main(String[] args) {

            LibrosDAO dao = new LibrosDAO();
            dao.crearTabla();

            Scanner sc = new Scanner(System.in);
            int opcion;

            do {
                System.out.println();
                System.out.println("--- Gestión de Biblioteca ---");
                System.out.println("1. Agregar libro");
                System.out.println("2. Mostrar libros");
                System.out.println("3. Actualizar libro");
                System.out.println("4. Eliminar libro por título");
                System.out.println("5. Salir");
                System.out.print("Seleccione una opción: ");

                opcion = sc.nextInt();
                sc.nextLine();

                switch (opcion) {

                    case 1:
                        System.out.println("--- Agregar Libro ---");

                        System.out.print("ID del libro: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Título: ");
                        String titulo = sc.nextLine();

                        System.out.print("Autor: ");
                        String autor = sc.nextLine();

                        System.out.print("Año: ");
                        int anio = sc.nextInt();

                        dao.insertar(new Libros(id, titulo, autor, anio));
                        System.out.println("Libro agregado.");
                        break;

                    case 2:
                        System.out.println("--- Lista de Libros ---");
                        List<Libros> lista = dao.obtenerTodas();

                        if (lista.isEmpty()) {
                            System.out.println("No hay libros.");
                        } else {
                            for (Libros l : lista) {
                                System.out.println(
                                        l.getId_libro() + " - " +
                                                l.getTitulo() + " | " +
                                                l.getAutor() + " | Año: " + l.getAnio()
                                );
                            }
                        }
                        break;

                    case 3:
                        System.out.println("--- Actualizar Libro ---");

                        System.out.print("ID del libro: ");
                        int idAct = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Nuevo título: ");
                        String nuevoTitulo = sc.nextLine();

                        System.out.print("Nuevo autor: ");
                        String nuevoAutor = sc.nextLine();

                        System.out.print("Nuevo año: ");
                        int nuevoAnio = sc.nextInt();

                        dao.actualizarAnio(idAct, nuevoTitulo, nuevoAutor, nuevoAnio);
                        System.out.println("Libro actualizado.");
                        break;

                    case 4:
                        System.out.println("--- Eliminar Libro ---");

                        System.out.print("Título a eliminar: ");
                        String tituloEliminar = sc.nextLine();

                        dao.eliminarPorTitulo(tituloEliminar);
                        System.out.println("Libro eliminado (si existía).");
                        break;

                    case 5:
                        System.out.println("Saliendo...");
                        break;

                    default:
                        System.out.println("Opción inválida.");
                }

            } while (opcion != 5);

            sc.close();
        }
    }