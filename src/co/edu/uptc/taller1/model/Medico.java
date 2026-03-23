package co.edu.uptc.taller1.model;

public class Medico extends Persona {
    private String especialidad;
    private String tarjetaProfesional;
    private String universidad;
    private int experienciaAnios;
    private String hospital;
    private String email;

    public Medico(int id, String nombre, String apellido, int edad, String telefono, 
                  String especialidad, String tarjetaProfesional, String universidad, 
                  int experienciaAnios, String hospital, String email) {
        super(id, nombre, apellido, edad, telefono);
        this.especialidad = especialidad;
        this.tarjetaProfesional = tarjetaProfesional;
        this.universidad = universidad;
        this.experienciaAnios = experienciaAnios;
        this.hospital = hospital;
        this.email = email;
    }

    
    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public String getTarjetaProfesional() { return tarjetaProfesional; }
    public void setTarjetaProfesional(String tp) { this.tarjetaProfesional = tp; }

    public String getUniversidad() { return universidad; }
    public void setUniversidad(String univ) { this.universidad = univ; }

    public int getExperienciaAnios() { return experienciaAnios; }
    public void setExperienciaAnios(int exp) { this.experienciaAnios = exp; }

    public String getHospital() { return hospital; }
    public void setHospital(String hosp) { this.hospital = hosp; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}