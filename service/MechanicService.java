package service;

import model.Mechanic;

import java.util.HashMap;
import java.util.Map;

public class MechanicService {

    private Map<Integer, Mechanic> mechanics;

    public MechanicService() {
        mechanics = new HashMap<>();
    }

    public void addMechanic(Mechanic mechanic) {
        mechanics.put(mechanic.getMechanicId(), mechanic);
        System.out.println("Mechanic added: " + mechanic.getName());
    }

    public Mechanic findBySpecialization(String specialization) {
        for (Mechanic m : mechanics.values()) {
            if (m.getSpecialization().equalsIgnoreCase(specialization)) {
                return m;
            }
        }
        return null;
    }

    public Map<Integer, Mechanic> getAllMechanics() {
        return mechanics;
    }

    public void listAllMechanics() {
        if (mechanics.isEmpty()) {
            System.out.println("No mechanics registered.");
            return;
        }

        for (Mechanic m : mechanics.values()) {
            m.displayDetails();
            System.out.println("-----------------------------");
        }
    }
}