package Producto;

public class Main {
    public static void main(String[] args) {
        Producto producto=new Producto("Alcachofa" , 400, 4);
        producto.modificarPrecio(500);
        producto.vender(producto.getCantidad());
        producto.mostrarInfo();
        System.out.println("--------------------");



    }
}
