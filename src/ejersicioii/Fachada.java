package ejersicioii;

import ejersicioii.Fundacionales;
import ejersicioii.Modelo.Estudiante;
import java.util.List;
public class Fachada {
    Fundacionales fund = new Fundacionales();
    public void agregarEstudiante (Estudiante est)
    {
        fund.agregarEstudiante(est);
    }
    public List<Estudiante> listarEstudiantes()
    {
        return fund.listarEstudiantes();
    }
    public List<Estudiante> busarPorId(int id)
    {
        return fund.buscarPorId(id);
    }
}
