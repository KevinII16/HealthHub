/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthTracking;
import java.io.Serializable;

/**
 * Class for health tracking records.
 * @author Savio Miano
 */
public class HealthRecord implements Trackable, Serializable {
   private int recordId;
    private String date;
    private String notes;

    public HealthRecord(int recordId, String date, String notes) {
        this.recordId = recordId;
        this.date = date;
        this.notes = notes;
    }

    public int getRecordId() {
        return recordId;
    }

    public void setRecordId(int recordId) {
        this.recordId = recordId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    /**
     * Builds a summary string shared by all health records.
     */
    
    @Override
    public String getSummary() {
        return "ID: " + recordId + " | Date: " + date + " | Notes: " + notes;
    }

    @Override
    public String toString() {
        return getSummary();
    }
}
