package Ejercicio2;

public class Libros {

    int id_libro;
    String titulo;
    String autor;
    int anio;

    public Libros(int id_libro, String titulo, String autor, int anio) {
        this.id_libro = id_libro;
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
    }

    public int getId_libro() { return id_libro; }
    public void setId_libro(int id_libro) { this.id_libro = id_libro; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }
}