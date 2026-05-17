package MODELO;

public class Alumno {
    int AlumnoId;
    String Nombre;
    int Edad;

    public Alumno(int AlumnoId, String Nombre, int Edad) {
        this.AlumnoId = AlumnoId;
        this.Nombre = Nombre;
        this.Edad = Edad;
    }
    public int getAlumnoId() {
        return AlumnoId;
    }
    public void setAlumnoId(int AlumnoId) {
        this.AlumnoId = AlumnoId;
    }
    public String getNombre() {
        return Nombre;
    }
    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }
    public int getEdad() {
        return Edad;
    }
    public void setEdad(int Edad) {
        this.Edad = Edad;
    }

    @Override
    public String toString() {
        return "Alumno{" +
                "AlumnoId=" + AlumnoId +
                ", Nombre='" + Nombre + '\'' +
                ", Edad=" + Edad +
                '}';
    }
}
