package service;

import model.Mechanic;

import java.util.ArrayList;
import java.util.List;

public class MechanicService {

    private List<Mechanic> mechanics;

    public MechanicService() {
        mechanics = new ArrayList<>();
    }

    public void addMechanic(Mechanic mechanic) {
        mechanics.add(mechanic);
        System.out.println("Mechanic added: " + mechanic.getName());
    }

    public Mechanic findBySpecialization(String specialization) {
        for (Mechanic m : mechanics) {
            if (m.getSpecialization().equalsIgnoreCase(specialization)) {
                return m;
            }
        }
        return null;
    }

    public List<Mechanic> getAllMechanics() {
        return mechanics;
    }

    public void listAllMechanics() {
        if (mechanics.isEmpty()) {
            System.out.println("No mechanics registered.");
            return;
        }
        for (Mechanic m : mechanics) {
            m.displayDetails();
            System.out.println("-----------------------------");
        }
    }
}
