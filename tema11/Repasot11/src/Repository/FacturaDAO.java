package Repository;

import Config.ConexionSQLite;
import Model.Factura;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FacturaDAO {
    ;
    public void CrearTabla(){
        String sql = "CREATE TABLE IF NOT EXISTS Factura ( idFactura INTEGER PRIMARY KEY AUTOINCREMENT, cantidad INTEGER)";

        try (Connection conn = ConexionSQLite.connect();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void InsertarTabla(Factura factura){
        String sql = "INSERT INTO Factura (cantidad) VALUES (?)";
        try (Connection conn = ConexionSQLite.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, factura.getCantidad());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void EliminarTabla(Factura factura){
        String sql= "DELETE FROM Factura WHERE idFactura=?";
        try (Connection conn = ConexionSQLite.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1,factura.getIdFactura());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void ModificarTabla(int idFactura,Factura factura){
        String sql = "UPDATE Factura SET cantidad = ? WHERE idFactura= ?";
        try (Connection conn = ConexionSQLite.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idFactura);
            pstmt.setInt(2, factura.getCantidad());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Factura> ObtenerTodas(){
        List<Factura> facturas = new ArrayList<>();
        String sql = "SELECT * FROM Factura";
        try (Connection conn = ConexionSQLite.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                facturas.add(new Factura(rs.getInt("idFactura"), rs.getInt("cantidad")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return facturas;
    }
}
