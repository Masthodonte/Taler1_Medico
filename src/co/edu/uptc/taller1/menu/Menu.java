package co.edu.uptc.taller1.menu;

import java.util.Scanner;
import co.edu.uptc.taller1.logic.Management;
import co.edu.uptc.taller1.model.Medico;

public class Menu {
    private Management management;
    private Scanner sc;

    public Menu() {
        management = new Management();
        sc = new Scanner(System.in);
    }

    public void ejecutar() {
        boolean continuar = true;
        while (continuar) {
            System.out.println("----- SISTEMA MÉDICO UPTC -----");
            System.out.println("[1] Crear Médico");
            System.out.println("[2] Buscar Médico (ID)");
            System.out.println("[3] Actualizar Médico");
            System.out.println("[4] Eliminar Médico");
            System.out.println("[5] Salir");
            
            try {
                int opcion = Integer.parseInt(sc.nextLine());
                switch (opcion) {
                    case 1: crear(); break;
                    case 2: buscar(); break;
                    case 3: actualizar(); break;
                    case 4: eliminar(); break;
                    case 5: continuar = false; break;
                    default: System.out.println("Opción no válida.");
                }
            } catch (Exception e) {
                System.out.println("Error: Ingrese un número válido.");
            }
        }
    }

    private void crear() {
        System.out.println("ID:"); int id = Integer.parseInt(sc.nextLine());
        System.out.println("Nombre:"); String nom = sc.nextLine();
        System.out.println("Apellido:"); String ape = sc.nextLine();
        System.out.println("Especialidad:"); String esp = sc.nextLine();
        
        Medico nuevo = new Medico(id, nom, ape, 30, "555", esp, "TP123", "UPTC", 5, "San Rafael", "doc@uptc.edu.co");
        management.agregarMedico(nuevo);
        System.out.println("¡Médico creado!");
    }

    private void buscar() {
        System.out.println("ID a buscar:");
        int id = Integer.parseInt(sc.nextLine());
        Medico m = management.buscarMedicoPorId(id);
        if (m != null) {
            System.out.println("Encontrado: " + m.getNombre() + " " + m.getApellido());
        } else {
            System.out.println("No encontrado.");
        }
    }

    private void actualizar() {
        System.out.println("ID del médico a modificar:");
        int id = Integer.parseInt(sc.nextLine());
        Medico existente = management.buscarMedicoPorId(id);
        
        if (existente != null) {
            System.out.println("Nuevo Nombre:"); String nom = sc.nextLine();
            System.out.println("Nueva Especialidad:"); String esp = sc.nextLine();
            
            Medico mAct = new Medico(id, nom, existente.getApellido(), existente.getEdad(), 
                                    existente.getTelefono(), esp, existente.getTarjetaProfesional(), 
                                    existente.getUniversidad(), existente.getExperienciaAnios(), 
                                    existente.getHospital(), existente.getEmail());
            
            management.actualizarMedico(id, mAct);
            System.out.println("¡Actualizado!");
        } else {
            System.out.println("No encontrado.");
        }
    }

    private void eliminar() {
        System.out.println("ID a eliminar:");
        int id = Integer.parseInt(sc.nextLine());
        if (management.eliminarMedico(id)) {
            System.out.println("¡Eliminado!");
        } else {
            System.out.println("No encontrado.");
        }
    }
}