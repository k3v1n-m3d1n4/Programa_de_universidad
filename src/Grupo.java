import java.util.ArrayList;
import java.util.List;

public class Grupo {
    private int Grado;
    private String Seccion;
    private String turno;
    List<Alumno> Alumnos=new ArrayList();

//    public Integer TotalAlumnos() {
//        return Alumnos.size();
//    }
    public void Indice_alumnosUni() {
        int cont=0;
        for (Alumno indice:Alumnos)
        {
            System.out.println(cont + ")" + indice.getMatricula() + " " + indice.getNombre() + " " + indice.getApellido());
            cont++;
        }
    }
    public void getAlumno(Alumno alumno) {
        Alumnos.add(alumno);
    }

    public Grupo(int grado, String seccion, String turno) {
        Grado = grado;
        Seccion = seccion;
        this.turno = turno;
    }

    public int getGrado() {
        return Grado;
    }

    public void setGrado(int grado) {
        Grado = grado;
    }

    public String getSeccion() {
        return Seccion;
    }

    public void setSeccion(String seccion) {
        Seccion = seccion;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    @Override
    public String toString() {
        return Grado + ' ' + Seccion + ' ' + turno;
    }
}
