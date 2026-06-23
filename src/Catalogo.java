import java.util.ArrayList;
import java.util.List;

public class Catalogo {

    List<Grupo> catalogo_grupos=new ArrayList();
    List<Alumno> catalogo_alumnos=new ArrayList();
    List<Materia> catalogo_materias=new ArrayList();


    public void CrearGrupo(Grupo grupo) {
        catalogo_grupos.add(grupo);
    }

    public void Indice_catalogoGrupos() {
        int cont=0;
        for (Grupo indice: catalogo_grupos)
        {
            System.out.println( cont + ") " + indice.getGrado() + " " + indice.getSeccion() + " (Turno " + indice.getTurno() + ")");
            cont ++;
        }
    }

    public void Indice_catalogoAlumnos() {
        int cont=0;
        for (Alumno indice:catalogo_alumnos)
        {
            System.out.println(cont + ")" + indice.getMatricula() + " " + indice.getNombre());
            cont++;
        }
    }

    public void Indice_catalogoMaterias() {
        int cont=0;
        for (Materia indice:catalogo_materias)
        {
            System.out.println(cont + ") " + indice.getNombre() + " Profesor encargado: " + indice.getProfesor().getNombre());
            cont++;
        }
    }

    public void CrearAlumno(Alumno alumno) {
        catalogo_alumnos.add(alumno);
    }

    public void AñadirMaterias(Materia materia) {
        catalogo_materias.add(materia);
    }



}
