package co.edu.uptc.taller1.model;

public class Paciente {
    private int idPaciente;
    private String nombreCompleto;
    private String diagnostico;
    private String fechaIngreso;
    private String tipoSangre;

    public Paciente(int idPaciente, String nombreCompleto, String diagnostico, String fechaIngreso, String tipoSangre) {
        this.idPaciente = idPaciente;
        this.nombreCompleto = nombreCompleto;
        this.diagnostico = diagnostico;
        this.fechaIngreso = fechaIngreso;
        this.tipoSangre = tipoSangre;
    }

    
    public int getIdPaciente() { return idPaciente; }
    public void setIdPaciente(int id) { this.idPaciente = id; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombre) { this.nombreCompleto = nombre; }

    public String getDiagnostico() { return diagnostico; }
    public void setDiagnostico(String diag) { this.diagnostico = diag; }

    public String getFechaIngreso() { return fechaIngreso; }
    public void setFechaIngreso(String fecha) { this.fechaIngreso = fecha; }

    public String getTipoSangre() { return tipoSangre; }
    public void setTipoSangre(String sangre) { this.tipoSangre = sangre; }
}