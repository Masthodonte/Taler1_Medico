package co.edu.uptc.taller1.model;

public class Horario {
    private String diaSemana;
    private String horaInicio;
    private String horaFin;
    private String turno; 
    private int duracionCita; 
    
    public Horario(String diaSemana, String horaInicio, String horaFin, String turno, int duracionCita) {
        this.diaSemana = diaSemana;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.turno = turno;
        this.duracionCita = duracionCita;
    }

    
    public String getDiaSemana() { return diaSemana; }
    public void setDiaSemana(String dia) { this.diaSemana = dia; }

    public String getHoraInicio() { return horaInicio; }
    public void setHoraInicio(String inicio) { this.horaInicio = inicio; }

    public String getHoraFin() { return horaFin; }
    public void setHoraFin(String fin) { this.horaFin = fin; }

    public String getTurno() { return turno; }
    public void setTurno(String turno) { this.turno = turno; }

    public int getDuracionCita() { return duracionCita; }
    public void setDuracionCita(int duracion) { this.duracionCita = duracion; }
}