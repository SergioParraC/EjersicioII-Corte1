package ejersicioii;

import java.util.ArrayList;
import java.util.List;
import ejersicioii.Modelo.Estudiante;
import java.util.stream.Collectors;

public class Fundacionales {
    List<Estudiante> listadoEstudiantes = new ArrayList<>();
    public void agregarEstudiante (Estudiante est)
    {
        listadoEstudiantes.add(est);
    }
    public List<Estudiante> listarEstudiantes()
    {
        return listadoEstudiantes;
    }
    public List<Estudiante> buscarPorId(int id)
    {
        return listadoEstudiantes.stream()
            .filter(e -> e.getID() == id)
            .collect(Collectors.toList());
    }
    
}
