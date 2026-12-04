/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthTracking;

/**
 * Subclass of HealthRecord used to store sleep duration and sleep quality.
 * @author Savio Miano
 */
public class SleepRecord extends HealthRecord {
    private double hoursSlept;
    private int quality;

    public SleepRecord(int recordId, String date, String notes, double hoursSlept, int quality) {
        super(recordId, date, notes);
        this.hoursSlept = hoursSlept;
        this.quality = quality;
    }

    public double getHoursSlept() {
        return hoursSlept;
    }

    public void setHoursSlept(double hoursSlept) {
        this.hoursSlept = hoursSlept;
    }

    public int getQuality() {
        return quality;
    }

    public void setQuality(int quality) {
        this.quality = quality;
    }

    @Override
    public String getSummary() {
        return "Sleep -> " + super.getSummary() + " | Hours: " + hoursSlept + " | Quality: " + quality + "/10";
    }
}
