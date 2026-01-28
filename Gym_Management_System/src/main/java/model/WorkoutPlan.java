package model;

public class WorkoutPlan {
    private int id;
    private String planName;
    private String description;

    public WorkoutPlan(int id, String planName, String description) {
        this.id = id;
        this.planName = planName;
        this.description = description;
    }

    public int getId() { return id; }
    public String getPlanName() { return planName; }
    public String getDescription() { return description; }

    @Override
    public String toString() {
        return "WorkoutPlan{" +
                "id=" + id +
                ", planName='" + planName + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
