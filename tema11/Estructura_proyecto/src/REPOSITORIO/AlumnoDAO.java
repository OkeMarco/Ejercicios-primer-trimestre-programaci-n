package REPOSITORIO;

import CONFIG.ConexionSQLite;
import MODELO.Alumno;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class AlumnoDAO {

    public void crearTablaAlumno() {
        String sql = "CREATE TABLE IF NOT EXISTS Tabla_Alumno (AlumnoId INTEGER PRIMARY KEY AUTOINCREMENT, nombre TEXT, edad INTEGER)";
        try (Connection conn = ConexionSQLite.connect();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void insertar(Alumno alumno) {
        String sql = "INSERT INTO Tabla_Alumno (Nombre, Edad) VALUES (?, ?)";
        try (Connection conn = ConexionSQLite.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, alumno.getNombre());
            pstmt.setInt(2, alumno.getEdad());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public ArrayList<Alumno> mostrarRegistrosAlumno() {
        ArrayList<Alumno> alumno = new ArrayList<>();
        String sql = "SELECT * FROM Tabla_Alumno";

        try (Connection conn = ConexionSQLite.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                alumno.add(new Alumno(
                        rs.getInt("AlumnoId"),
                        rs.getString("nombre"),
                        rs.getInt("edad")

                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return alumno;
    }
}
