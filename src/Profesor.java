public class Profesor {
    private String Nombre;
    private int Edad;
    private String Especialidad;

    public Profesor(String nombre, int edad, String especialidad) {
        Nombre = nombre;
        Edad = edad;
        Especialidad = especialidad;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public int getEdad() {
        return Edad;
    }

    public void setEdad(int edad) {
        Edad = edad;
    }

    public String getEspecialidad() {
        return Especialidad;
    }

    public void setEspecialidad(String especialidad) {
        Especialidad = especialidad;
    }
}
