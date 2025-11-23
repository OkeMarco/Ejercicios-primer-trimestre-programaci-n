package Libro;

public class Libro {
    private String titulo;
    private String autor;
    private Boolean prestado;
    public Libro(){

    }
    public Libro(String titulo, String autor, Boolean prestado){
        this.titulo = titulo;
        this.autor = autor;
        this.prestado = prestado;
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
    public Boolean getPrestado() {
        return prestado;
    }
    public void setPrestado(Boolean prestado) {
        this.prestado = prestado;
    }
    public boolean prestar(){
        if(this.prestado=false){
            this.prestado=true;
            System.out.println("No prestado");

        }
        return prestado;
    }


        public boolean devolver(){
            if(this.prestado=true){
                this.prestado=false;
                System.out.println("Prestado");

            }
            return prestado;
        }
        public void estado(){
        System.out.println(prestar());
        System.out.println(devolver());
        }

    }


