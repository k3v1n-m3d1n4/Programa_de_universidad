import java.util.ArrayList;
import java.util.List;

public class Alumno {
    private int Matricula;
    private String Nombre;
    private String Apellido;
    private String sexo;
    private int Telefono;
    private String correo;
    List<Materia> Materias = new ArrayList();

    public void indice_materiasUni() {
        int cont=0;
        for (Materia indice:Materias)
        {
            System.out.println(cont + ") " + indice.getNombre() + " Profesor encargado: " + indice.getProfesor().getNombre());
            cont++;
        }
    }

    public void getMateria(Materia materia) {
        Materias.add(materia);
    }

    public Alumno(int matricula, String nombre, String apellido, String sexo, int telefono, String correo) {
        Matricula = matricula;
        Nombre = nombre;
        Apellido = apellido;
        this.sexo = sexo;
        Telefono = telefono;
        this.correo = correo;
    }

    public int getMatricula() {
        return Matricula;
    }

    public void setMatricula(int matricula) {
        Matricula = matricula;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public String getApellido() {
        return Apellido;
    }

    public void setApellido(String apellido) {
        Apellido = apellido;
    }

    public int getTelefono() {
        return Telefono;
    }

    public void setTelefono(int telefono) {
        Telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    @Override
    public String toString() {
        return "Alumno{" +
                "Matricula=" + Matricula +
                ", Nombre='" + Nombre + '\'' +
                ", Apellido='" + Apellido + '\'' +
                '}';
    }
}
