package MODEL;

public class Estudiantes {
    String id_estudiante;
    String nombre_estudiante;
    String apellido_estudiante;
    int edad_estudiante;
    String curso_estudiante;

    public Estudiantes(){}

    public Estudiantes(String id_estudiante, String nombre_estudiante, String apellido_estudiante, int edad_estudiante, String curso_estudiante){
        this.id_estudiante=id_estudiante;
        this.nombre_estudiante=nombre_estudiante;
        this.apellido_estudiante=apellido_estudiante;
        this.edad_estudiante=edad_estudiante;
        this.curso_estudiante=curso_estudiante;
    }
    public String getId_estudiante() {
        return id_estudiante;
    }
    public void setId_estudiante(String id_estudiante) {
        this.id_estudiante = id_estudiante;
    }
    public String getNombre_estudiante() {
        return nombre_estudiante;
    }
    public void setNombre_estudiante(String nombre_estudiante) {
        this.nombre_estudiante = nombre_estudiante;
    }
    public String getApellido_estudiante() {
        return apellido_estudiante;
    }
    public void setApellido_estudiante(String apellido_estudiante) {
        this.apellido_estudiante = apellido_estudiante;
    }
    public int getEdad_estudiante() {
        return edad_estudiante;
    }
    public void setEdad_estudiante(int edad_estudiante) {
        this.edad_estudiante = edad_estudiante;
    }
    public String getCurso_estudiante() {
        return curso_estudiante;
    }
    public void setCurso_estudiante(String curso_estudiante) {
        this.curso_estudiante = curso_estudiante;
    }

}
