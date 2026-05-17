package REPOSITORIO;

import CONFIG.ConexionSQLite;
import MODELO.Alumno;
import MODELO.Asignatura;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class AsignaturaDAO {
    public void insertar(Asignatura asignatura) {
        String sql = "INSERT INTO Tabla_Asignatura (nombre) VALUES (?)";
        try (Connection conn = ConexionSQLite.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, asignatura.getNombre());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public ArrayList<Asignatura> mostrarRegistrosAsignatura() {
        ArrayList<Asignatura> asignatura = new ArrayList<>();
        String sql = "SELECT * FROM Tabla_Alumno";

        try (Connection conn = ConexionSQLite.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                asignatura.add(new Asignatura(
                        rs.getInt("idAsignatura"),
                        rs.getString("nombre")

                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return asignatura;
    }
}




