/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package WellnessGoals;

/**
 *
 * @author Kevin Alabi
 */
public class Progress {
    private String goalName;
    private int dailyTarget;
    private int amountCompleted;
    private int percentage;

    public Progress(String goalName, int dailyTarget, int amountCompleted) {
        this.goalName = goalName;
        this.dailyTarget = dailyTarget;
        this.amountCompleted = amountCompleted;
        calculatePercentage();
    }

    public void calculatePercentage() {
        if (dailyTarget <= 0) {
            percentage = 0;
        } else {
            percentage = (int) Math.round((amountCompleted * 100.0) / dailyTarget
            );
        }
        percentage = Math.min(percentage, 100);
    }
    public String getGoalName() {
        return goalName;
    }
    public int getDailyTarget() {
        return dailyTarget;
    }
    public int getAmountCompleted() {
        return amountCompleted;
    }
    public int getPercentage() {
        return percentage;
    }
}
