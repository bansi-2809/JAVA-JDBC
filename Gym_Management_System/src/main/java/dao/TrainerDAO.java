package dao;

import model.Trainer;
import java.util.ArrayList;
import java.util.List;

public class TrainerDAO {
    private List<Trainer> trainers = new ArrayList<>();

    public void addTrainer(Trainer trainer) {
        trainers.add(trainer);
        System.out.println("Trainer added successfully!");
    }

    public void viewTrainers() {
        if (trainers.isEmpty()) {
            System.out.println("No trainers found.");
        } else {
            for (Trainer t : trainers) {
                System.out.println(t);
            }
        }
    }
}
