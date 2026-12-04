/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthTracking;

/**
 * Subclass used to store vital signs such as weight,
 * heart rate, and blood pressure.
 * @author Savio Miano
 */
public class VitalsRecord extends HealthRecord {
    private double weight;
    private int heartRate;
    private String bloodPressure;

    public VitalsRecord(int recordId, String date, String notes, double weight, int heartRate, String bloodPressure) {
        super(recordId, date, notes);
        this.weight = weight;
        this.heartRate = heartRate;
        this.bloodPressure = bloodPressure;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public int getHeartRate() {
        return heartRate;
    }

    public void setHeartRate(int heartRate) {
        this.heartRate = heartRate;
    }

    public String getBloodPressure() {
        return bloodPressure;
    }

    public void setBloodPressure(String bloodPressure) {
        this.bloodPressure = bloodPressure;
    }

    @Override
    public String getSummary() {
        return "Vitals -> " + super.getSummary() + " | Weight: " + weight + "kg | HR: " + heartRate + " | BP: " + bloodPressure;
    }
}
