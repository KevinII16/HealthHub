/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthTracking;

/**
 * Subclass of HealthRecord used to store physical activity details.
 * @author Savio Miano
 */
public class ActivityLog extends HealthRecord {
    private String activityType;
    private int durationMins;
    private int steps;

    public ActivityLog(int recordId, String date, String notes, String activityType, int durationMins, int steps) {
        super(recordId, date, notes);
        this.activityType = activityType;
        this.durationMins = durationMins;
        this.steps = steps;
    }

    public String getActivityType() {
        return activityType;
    }

    public void setActivityType(String activityType) {
        this.activityType = activityType;
    }

    public int getDurationMins() {
        return durationMins;
    }

    public void setDurationMins(int durationMins) {
        this.durationMins = durationMins;
    }

    public int getSteps() {
        return steps;
    }

    public void setSteps(int steps) {
        this.steps = steps;
    }

    @Override
    public String getSummary() {
        return "Activity -> " + super.getSummary() + " | Type: " + activityType + " | Mins: " + durationMins + " | Steps: " + steps;
    }
}
