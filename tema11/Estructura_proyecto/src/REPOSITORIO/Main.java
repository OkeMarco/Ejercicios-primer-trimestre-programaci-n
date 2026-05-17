package REPOSITORIO;

import CONFIG.ConexionSQLite;
import MODELO.Alumno;
import MODELO.Asignatura;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ConexionSQLite objConexionSQLite = new ConexionSQLite();
        boolean resultado= objConexionSQLite.esConexionCorrecta();

        if(resultado){
            AlumnoDAO alumnoDAO = new AlumnoDAO();
            AsignaturaDAO asignaturaDAO = new AsignaturaDAO();
//            alumnoDAO.crearTablaAlumno();

            //Cracion objetos alumnos y asignatura
            Alumno objalumno1= new Alumno(0,"Miguel", 23);
            Alumno objalumno2= new Alumno(0,"Pepe", 13);
            Alumno objalumno3= new Alumno(0,"Miguelo", 33);
            Asignatura objAsignatura= new Asignatura(0, "Programacion");
            Asignatura objAsignatura1 = new Asignatura(0, "Base de datos");
            //Llamamos e insertamos
//            alumnoDAO.insertar(objalumno1);
//            alumnoDAO.insertar(objalumno2);
//            alumnoDAO.insertar(objalumno3);
//            asignaturaDAO.insertar(objAsignatura1);
//            asignaturaDAO.insertar(objAsignatura);

            ArrayList<Alumno> objArrayList= new ArrayList<Alumno>();
            objArrayList= alumnoDAO.mostrarRegistrosAlumno();

            for(Alumno recorrer:objArrayList){
                System.out.println(recorrer);
            }
                asignaturaDAO.mostrarRegistrosAsignatura();
                    System.out.println("Conexion Correcta");

        }else{
            System.out.println("Conexion Incorrecta");
        }

    }
}
