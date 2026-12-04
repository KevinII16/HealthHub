/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package WellnessGoals;
import healthTracking.Trackable;

/**
 *
 * @author Kevin Alabi
 */
public class Habit extends WellnessActivity implements Trackable {

    public Habit(String habitName, String date,
                 String duration, String notes) {
        super(habitName, date, duration, notes);
    }

    public String getHabitName() {
        return getActivityName();
    }

    @Override
    public String getActivityType() {
        return "Habit";
    }

    @Override
    public String getSummary() {
        return getHabitName() + " - " + getDuration()
                + " on " + getDate();
    }
}