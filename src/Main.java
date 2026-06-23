import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int menu_princ = 0;

        Universidad universidad = new Universidad("UTT", new Direccion("NOSE", "SSS"));
        Catalogo catalogo = new Catalogo();
        Grupo grupo1=new Grupo(5, "C", "Matutino");
        catalogo.CrearGrupo(grupo1);
        Grupo grupo2=new Grupo(2, "D", "Nocturno");
        catalogo.CrearGrupo(grupo2);
        Alumno alumno1= new Alumno(25420023, "Kevin", "Ordaz", "Masculino", 1234567, "123@uttcampus.edu.mx");
        catalogo.CrearAlumno(alumno1);
        Alumno alumno2= new Alumno(23421056, "Alejandro", "Perez", "Masculino", 345678, "234@uttcampus.edu.mx");
        catalogo.CrearAlumno(alumno2);
        Materia materia1=new Materia("POO", new Profesor("Ramiro", 38, "Desarrollo de software"));
        catalogo.AñadirMaterias(materia1);
        Materia materia2=new Materia("BD", new Profesor("Ana", 40, "Analisis de datos"));
        catalogo.AñadirMaterias(materia2);

        do {
                System.out.println("1) Creación de catalogo.");
                System.out.println("2) Asignaciones.");
                System.out.println("3) Ver datos.");
                System.out.println("4) Salir");
                menu_princ = sc.nextInt();

                switch (menu_princ) {   //Primer Switch

                    case 1:

                        System.out.println("1) Crear un grupo.");
                        System.out.println("2) Crear un alumno.");
                        System.out.println("3) Crear una materia.");
                        System.out.println("Selecciona una opcion:");
                        int menu_creaciones = sc.nextInt();

                        switch (menu_creaciones) {
                            case 1:
                                System.out.println("Ingresa el grado:");
                                int grado_1 = sc.nextInt();
                                System.out.println("Ingresa la seccion:");
                                String secc_1 = sc.next();
                                System.out.println("Ingresa el turno.");
                                String turn_1 = sc.next();
                                Grupo grupo = new Grupo(grado_1, secc_1, turn_1);
                                catalogo.CrearGrupo(grupo);
                                System.out.println("Grupo creado");
                                break;
                            case 2:
                                System.out.println("Ingresa la matricula:");
                                int matr = sc.nextInt();
                                System.out.println("Ingresa el nombre:");
                                String nombre = sc.next();
                                System.out.println("Ingresa el apellido:");
                                String apellido = sc.next();
                                System.out.println("Ingresa el genero:");
                                String sexo = sc.next();
                                System.out.println("Ingresa el numero de telefono:");
                                int telefono = sc.nextInt();
                                System.out.println("Ingresa el correo:");
                                String correo = sc.next();
                                Alumno alumno = new Alumno(matr, nombre, apellido, sexo, telefono, correo);
                                catalogo.CrearAlumno(alumno);
                                System.out.println("Alumno creado.");
                                break;
                            case 3:
                                System.out.println("Ingresa el nombre de la materia:");
                                String nom_mat = sc.next();
                                System.out.println("PROFESOR ASIGNADO.");
                                System.out.println("Ingresa el nombre:");
                                String nom_prof = sc.next();
                                System.out.println("Ingresa la edad:");
                                int edad_prof = sc.nextInt();
                                System.out.println("Ingresa la especialidad:");
                                String especialidad = sc.next();
                                Materia materia = new Materia(nom_mat, new Profesor(nom_prof, edad_prof, especialidad));
                                catalogo.AñadirMaterias(materia);
                                System.out.println("Materia creaada.");
                                break;
                            default:
                                System.out.println("Opcion invalida.");
                        }
                        break;

                    case 2:

                        System.out.println("1) Asignar un grupo a la universidad.");
                        System.out.println("2) Asignar un alumno a un grupo.");
                        System.out.println("3) Asignar una materia a un alumno.");
                        System.out.println("Selecciona una opcion:");
                        int menu_asignaciones = sc.nextInt();
                        switch (menu_asignaciones)      //Segundo Switch
                        {
                            case 1:
                                if (catalogo.catalogo_grupos.size() > 0) {
                                    catalogo.Indice_catalogoGrupos();
                                    int dec;
                                    do {
                                        System.out.println("Selecciona un grupo:");
                                        int g = sc.nextInt();
                                        Grupo grupoelegido = catalogo.catalogo_grupos.get(g);
                                        universidad.getGrupo(grupoelegido);
                                        System.out.println("Grupo añadido.");
                                        System.out.println("Desea añadir otro grupo? (1=si/2=no)");
                                        dec = sc.nextInt();
                                    } while (dec != 2);
                                } else {
                                    System.out.println("No hay ningun grupo en el catalogo.");
                                }
                                break;
                            case 2:
                                if (catalogo.catalogo_alumnos.size() > 0 && universidad.grupos.size() > 0) {
                                    catalogo.Indice_catalogoAlumnos();
                                    System.out.println("Seleccione a un alumno:");
                                    int alum = sc.nextInt();
                                    Alumno alumnoElegido = catalogo.catalogo_alumnos.get(alum);

                                    System.out.println("GRUPOS DE LA UNIVERSIDAD");
                                    universidad.Indice_gruposUni();
                                    System.out.println("Seleccione una opcion:");
                                    int g_uni = sc.nextInt();
                                    universidad.grupos.get(g_uni).getAlumno(alumnoElegido);
                                    System.out.println("Alumno asignado al grupo.");

                                } else {
                                    System.out.println("No hay alumnos en el catalogo y/o tampoco grupos en la uni.");
                                }
                                break;
                            case 3:
                                System.out.println("ASIGNAR MATERIAS");
                                catalogo.Indice_catalogoMaterias();
                                System.out.println("Selecciona una materia:");
                                int mat = sc.nextInt();
                                Materia materiaElegida = catalogo.catalogo_materias.get(mat);
                                System.out.println("Grupos");
                                universidad.Indice_gruposUni();
                                System.out.println("Selecciona una opción:");
                                int gr = sc.nextInt();
                                System.out.println("Alumnos");
                                universidad.grupos.get(gr).Indice_alumnosUni();
                                System.out.println("Selecciona un alumno:");
                                int alumn = sc.nextInt();
                                universidad.grupos.get(gr).Alumnos.get(alumn).getMateria(materiaElegida);
                                break;
                            default:
                                System.out.println("Opcion invalida.");
                        }
                        break;

                    case 3:

                        System.out.println("1) Ver el total de grupos en la uni.");
                        System.out.println("2) Ver alumnos de un grupo.");
                        System.out.println("3) Ver Materias de un alumno");
                        System.out.println("Selecciona una opcion:");
                        int menu_verdatos = sc.nextInt();
                        switch (menu_verdatos)         //Tercer Switch
                        {
                            case 1:
                                System.out.println("Total de grupos en la uni: " + universidad.grupos.size());
                                break;
                            case 2:
                                universidad.Indice_gruposUni();
                                System.out.println("A que grupo desea acceder:");
                                int opc = sc.nextInt();
                                universidad.grupos.get(opc).Indice_alumnosUni();
                                break;
                            case 3:
                                universidad.Indice_gruposUni();
                                System.out.println("Selecciona el grupo del que desea ver sus materias:");
                                int opc2 = sc.nextInt();
                                universidad.grupos.get(opc2).Indice_alumnosUni();
                                System.out.println("Selecciona al alumno:");
                                int opc3 = sc.nextInt();
                                universidad.grupos.get(opc2).Alumnos.get(opc3).indice_materiasUni();
                                break;
                            default:
                                System.out.println("Opcion invalida.");
                        }
                        break;
                    case 4:
                        System.out.println("Adios.");
                        break;
                    default:
                        System.out.println("Opcion invalida.");
                }
        } while (menu_princ!=4);
    }
}