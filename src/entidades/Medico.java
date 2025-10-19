package entidades;

public class Medico {
    private int id;
    private String nombre;
    private String apellido;
    private String especialidad;
    private double costoConsulta;


    public Medico(String nombre, String apellido, String especialidad, double costoConsulta){
        this.nombre=nombre;
        this.apellido=apellido;
        this.especialidad=especialidad;
        this.costoConsulta=costoConsulta;
    }

    public Medico(int id, String nombre, String apellido, String especialidad, double costoConsulta){
        this.id=id;
        this.nombre=nombre;
        this.apellido=apellido;
        this.especialidad=especialidad;
        this.costoConsulta=costoConsulta;
    }

    public int getId(){ return id; }
    public void setId(int id) { this.id=id; }
    public String getNombre(){return nombre;}
    public void setNombre(String nombre) {this.nombre=nombre;}
    public String getApellido(){return apellido;}
    public void setApellido(String apellido) {this.apellido=apellido;}
    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }
    public double getCostoConsulta() { return costoConsulta; }
    public void setCostoConsulta(double costoConsulta) { this.costoConsulta = costoConsulta; }
}

