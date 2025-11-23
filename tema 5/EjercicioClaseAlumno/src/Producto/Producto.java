package Producto;

import Persona.Persona;

public class Producto {
    private String nombre;
    private double precio;
    private int cantidad;
    public Producto(){

    }
    public Producto(String nombre, int precio, int cantidad){
        this.nombre=nombre;
        this.precio=precio;
        this.cantidad=cantidad;
    }
    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    public double getPrecio(){
        return precio;
    }
    public void setPrecio(double precio){
        this.precio=precio;
    }
    public int getCantidad(){
        return cantidad;
    }
    public void setCantidad(int cantidad){
        this.cantidad=cantidad;
    }

    public double modificarPrecio(double nuevoPrecio){
        return precio= nuevoPrecio;
    }
    public int vender(int cantidadVendida){
        if(cantidadVendida<cantidad){
            System.out.println("La cantidad vendida es: " + cantidadVendida + "exito");
            return cantidadVendida;
        }
        else{
            System.out.println("La cantidad vendida es: " + cantidadVendida + " 'falta de stock' ");
            return cantidadVendida;
        }
    }

    public void mostrarInfo(){
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Precio: " + this.precio);
        System.out.println("Cantidad: " + this.cantidad);
    }
}

