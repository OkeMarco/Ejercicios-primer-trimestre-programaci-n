package MODEL;

public class Libros {
    int idLibro;
    String titulo;
    String autor;
    int anio;

  public Libros(int idLibro, String titulo, String autor, int anio){
      this.idLibro = idLibro;
      this.titulo = titulo;
      this.autor = autor;
      this.anio = anio;
  }
  public int getIdLibro() {
    return idLibro;
  }
  public void setIdLibro(int idLibro) {
      this.idLibro = idLibro;
  }
  public String getTitulo() {
      return titulo;
  }
  public void setTitulo(String titulo) {
      this.titulo = titulo;
  }
  public String getAutor() {
      return autor;
  }

  public void setAutor(String autor) {
      this.autor = autor;
  }
  public int getAnio() {
      return anio;
  }
  public void setAnio(int anio) {
      this.anio = anio;
  }

}
