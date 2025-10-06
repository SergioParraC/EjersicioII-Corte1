package ejersicioii.Modelo;

public class Estudiante {
    public int Id;
    public String Nombre;
    
    public Estudiante (int id, String nombre)
    {
        this.Id = id;
        this.Nombre = nombre;
    }
    public int getID()
    {
        return this.Id;
    }
    public String obteberEstudiante ()
    {
        return "Id: " + this.Id + " Nombre: " + this.Nombre + "\n";
    }
}
