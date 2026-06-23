import java.util.ArrayList;
import java.util.List;

public class Materia {
    private String Nombre;
    private Profesor profesor;
    private int Calif;

    public Materia(String nombre, Profesor profesor) {
        Nombre = nombre;
        this.profesor = profesor;
    }

    public int getCalif() {
        return Calif;
    }

    public void setCalif(int calif) {
        Calif = calif;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public void setProfesor(Profesor profesor) {
        this.profesor = profesor;
    }
}
