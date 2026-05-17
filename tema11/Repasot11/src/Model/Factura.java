package Model;

public class Factura {
    int idFactura;
    int cantidad;

    public Factura(int idFactura, int cantidad) {
        this.idFactura = idFactura;
        this.cantidad = cantidad;
    }
    public int getIdFactura() {
        return idFactura;
    }
    public void setIdFactura(int idFactura) {
        this.idFactura = idFactura;
    }
    public int getCantidad() {
        return cantidad;
    }
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    @Override
    public String toString() {
        return "Factura{" + "idFactura=" + idFactura + ", cantidad=" + cantidad + '}';
    }
}
