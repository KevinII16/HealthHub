/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package WellnessGoals;

/**
 *
 * @author Kevin Alabi
 */
public abstract class WellnessActivity {

    private String activityName;
    private String date;
    private String duration;
    private String notes;

    public WellnessActivity(String activityName, String date,
                             String duration, String notes) {
        this.activityName = activityName;
        this.date = date;
        this.duration = duration;
        this.notes = notes;
    }

    public String getActivityName() {
        return activityName;
    }

    public String getDate() {
        return date;
    }

    public String getDuration() {
        return duration;
    }

    public String getNotes() {
        return notes;
    }

    public abstract String getActivityType();
}