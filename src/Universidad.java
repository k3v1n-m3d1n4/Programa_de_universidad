import java.util.ArrayList;
import java.util.List;

public class Universidad {
    private String Nombre;
    private Direccion direccion;
    List<Grupo> grupos=new ArrayList();

    public void getGrupo(Grupo grupo) {
        grupos.add(grupo);
    }

    public void Indice_gruposUni() {
    int cont=0;
    for (Grupo indice:grupos)
    {
        System.out.println(cont + ")" + indice.getGrado() + " " + indice.getSeccion() + " (" + indice.getTurno()+ ")");
        cont++;
    }
}

    public Universidad(String nombre, Direccion direccion) {
        Nombre = nombre;
        this.direccion = direccion;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }
}