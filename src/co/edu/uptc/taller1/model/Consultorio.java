package co.edu.uptc.taller1.model;

public class Consultorio {
    private int numero;
    private int piso;
    private String edificio;
    private String estado;
    private int capacidad;

    public Consultorio(int numero, int piso, String edificio, String estado, int capacidad) {
        this.numero = numero;
        this.piso = piso;
        this.edificio = edificio;
        this.estado = estado;
        this.capacidad = capacidad;
    }

    
    public int getNumero() { return numero; }
    public void setNumero(int numero) { this.numero = numero; }

    public int getPiso() { return piso; }
    public void setPiso(int piso) { this.piso = piso; }

    public String getEdificio() { return edificio; }
    public void setEdificio(String edificio) { this.edificio = edificio; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public int getCapacidad() { return capacidad; }
    public void setCapacidad(int cap) { this.capacidad = cap; }
}