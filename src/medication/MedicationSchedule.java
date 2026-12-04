/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medication;

import java.io.Serializable;

/**
 *
 * @author Rostyslav Kuznets
 */
public class MedicationSchedule implements Serializable {

    private String medicationName, doseTimes, startDate, endDate;
    private int timesPerDay;

    public MedicationSchedule() {

    }

    public MedicationSchedule(String medicationName, int timesPerDay, String doseTimes, String startDate, String endDate) {
        this.medicationName = medicationName;
        this.timesPerDay = timesPerDay;
        this.doseTimes = doseTimes;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public String getMedicationName() {
        return medicationName;
    }

    public void setMedicationName(String medicationName) {
        this.medicationName = medicationName;
    }

    public int getTimesPerDay() {
        return timesPerDay;
    }

    public void setTimesPerDay(int timesPerDay) {
        this.timesPerDay = timesPerDay;
    }

    public String getDoseTimes() {
        return doseTimes;
    }

    public void setDoseTimes(String doseTimes) {
        this.doseTimes = doseTimes;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    @Override
    public String toString() {
        return medicationName + ", " + timesPerDay + " times a day at " + doseTimes + ", from " + startDate + " to " + endDate;
    }
}
