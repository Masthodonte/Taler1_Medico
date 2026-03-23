package co.edu.uptc.taller1.logic;

import co.edu.uptc.taller1.model.Medico;
import java.util.ArrayList;

public class Management {
    private ArrayList<Medico> medicos;

    public Management() {
        this.medicos = new ArrayList<>();
    }

    public void agregarMedico(Medico nuevoMedico) {
        medicos.add(nuevoMedico);
    }

    public Medico buscarMedicoPorId(int idBusqueda) {
        for (Medico m : medicos) {
            if (m.getId() == idBusqueda) {
                return m;
            }
        }
        return null;
    }

    public boolean actualizarMedico(int idBusqueda, Medico medicoActualizado) {
        for (int i = 0; i < medicos.size(); i++) {
            if (medicos.get(i).getId() == idBusqueda) {
                medicos.set(i, medicoActualizado);
                return true;
            }
        }
        return false;
    }

    public boolean eliminarMedico(int idBusqueda) {
        return medicos.removeIf(m -> m.getId() == idBusqueda);
    }

    public ArrayList<Medico> getTodosLosMedicos() {
        return medicos;
    }
}