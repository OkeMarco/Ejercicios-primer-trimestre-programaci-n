package REPOSITORY;

import CONFIG.ConexionSQLite;
import MODEL.Estudiantes;

import java.sql.*;
import java.util.ArrayList;

public class EstudiantesDAO {
    public void crearTabla(){
        String sql= "CREATE TABLE IF NO EXISTS Tabla_Estudiantes(id_estudiante INTEGER PRIMARY KEY AUTOINCREMENT, nombre_estudiante TEXT, apellido_estudiante TEXT, edad_estudiante NUMBER, curso_estudiante TEXT)";
        try (Connection conn = ConexionSQLite.connect();
             Statement statement= conn.createStatement()){
            statement.execute(sql);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public ArrayList<Estudiantes> listarEstudiantes(){
        ArrayList<Estudiantes> estudiantes=new ArrayList<>();
        String sql = "SELECT * FROM Tabla_Estudiantes";
        try(Connection conn= ConexionSQLite.connect();
            PreparedStatement statement = conn.createStatement()) {
            statement.execute(sql);
            ResultSet rs= statement.executeQuery()){
            while(rs.next()){
                Estudiantes estudiante=new Estudiantes(
                        rs.getInt("id_estudiante"),
                        rs.getString("")
                );

            }
            }
        }

    }
}
