package ejersicioii;

import javax.swing.JOptionPane;
import ejersicioii.Fachada;
import ejersicioii.Modelo.Estudiante;
import java.util.List;

public class EjersicioII {

    public static void main(String[] args) {
        Fachada fach = new Fachada();
        boolean continua = true;
        while(continua)
        {
            String entrada = JOptionPane.showInputDialog(""
                + "===== MEN´ PRINCIPAL ===== \n"
                + "1. Agregar estudiante\n"
                + "2. Listar estudiantes\n"
                + "3. Buscar estudiante por ID\n"
                + "4. Salir");
            switch (entrada)
            {
                case "1":
                    try
                    {
                        int id = Integer.parseInt(JOptionPane.showInputDialog("Ingrese un ID: "));
                        String nombre = JOptionPane.showInputDialog("Ingrese el nombre: ");
                        Estudiante est = new Estudiante(id, nombre);
                        fach.agregarEstudiante(est);
                        JOptionPane.showMessageDialog(null, "Estudiante añadido correctamente");
                    }
                    catch(Exception ex)
                    {
                        JOptionPane.showMessageDialog(null, "ingrese un valor entero", "Advertencia", JOptionPane.WARNING_MESSAGE);
                    }
                    break;
                case "2":
                    List<Estudiante> listado = fach.listarEstudiantes();
                    if (listado.isEmpty())
                    {
                        JOptionPane.showMessageDialog(null, "No se encontraron estudiantes");
                    }
                    else
                    {
                        listarEstudiantes(listado,"Los estudiantes almacenados son:");
                    }
                    break;
                case "3":
                    int id = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el ID"));
                    List<Estudiante> est = fach.busarPorId(id);
                    if (est.isEmpty())
                    {
                        JOptionPane.showMessageDialog(null, "No se encontraron estudiantes");
                    }
                    else
                    {
                        listarEstudiantes(est, "Se econtró el esutidante: ");
                    }
                    break;
                case "4":
                    JOptionPane.showMessageDialog(null, "Saliendo del programa");
                    continua = false;
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Ingrese un valor dentro del menú");
                    break;
            }
        }
        
    }
    private static void listarEstudiantes (List<Estudiante> listado, String mensaje)
        {
            mensaje = mensaje + "\n\n";
            for (Estudiante est : listado)
            {
                mensaje = mensaje + est.obteberEstudiante();
            }
            JOptionPane.showMessageDialog(null, mensaje);
        }
    
}
