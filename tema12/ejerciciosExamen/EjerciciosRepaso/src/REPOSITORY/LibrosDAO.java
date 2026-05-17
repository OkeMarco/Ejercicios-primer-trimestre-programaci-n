package REPOSITORY;

import CONFIG.ConexionSQLite;
import MODEL.Libros;

import java.sql.*;
import java.util.ArrayList;

public class LibrosDAO {
public void crearTabla(){
 String sql = "CREATE TABLE IF NOT EXISTS Tabla_Libros(idLibro INTEGER PRIMARY KEY AUTOINCREMENT, titulo TEXT, autor TEXT, anio INTEGER)";
    try (Connection conn = ConexionSQLite.connect();
         Statement stmt = conn.createStatement()) {
        stmt.execute(sql);
    } catch (SQLException e) {
        e.printStackTrace();
    }
}

public void insertarLibro(String titulo, String autor, int anio){
    String sql= "INSERT INTO Tabla_Libros(titulo,autor,anio) VALUES(?,?,?)";
    try (Connection conn = ConexionSQLite.connect();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        pstmt.setString(1,titulo);
        pstmt.setString(2,autor);
        pstmt.setInt(3,anio);
        pstmt.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
    }


}
    public ArrayList<Libros> listarLibros(){
        ArrayList<Libros> lista = new ArrayList<>();
        String sql = "SELECT * FROM Tabla_Libros";
        try (Connection conn = ConexionSQLite.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while(rs.next()){
                Libros libro = new Libros(
                        rs.getInt("idLibro"),
                        rs.getString("titulo"),
                        rs.getString("autor"),
                        rs.getInt("anio")
                );
                lista.add(libro);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
    public void eliminarLibro(String titulo){
        String sql = "DELETE FROM Tabla_Libros WHERE titulo = ?";
        try (Connection conn = ConexionSQLite.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, titulo);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void actualizarLibro(String titulo, int anio){
        String sql = "UPDATE  Tabla_Libros SET anio = ? WHERE titulo = ?";
        try (Connection conn = ConexionSQLite.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, anio);
            pstmt.setString(2, titulo);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    }


