package Repository;

import Model.Factura;

public class main {
    public static void main(String[] args) {
    FacturaDAO facturaDAO = new FacturaDAO();
//    facturaDAO.CrearTabla();
//    facturaDAO.InsertarTabla(new Factura(5,6));
//    facturaDAO.ObtenerTodas();
    facturaDAO.ModificarTabla(5, new Factura(9,12));


    }
}
