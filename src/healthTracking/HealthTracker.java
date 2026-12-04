/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthTracking;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

/**
 * Manager class responsible for storing HealthRecord objects in an ArrayList
 * @author Savio Miano
 */
public class HealthTracker {
    private ArrayList<HealthRecord> records;
    private final String fileName = "healthRecords.dat";
    
    /**
     * Starts the list and loads previously saved records from disk if any.
     */
    
    public HealthTracker() {
        records = new ArrayList<>();
        loadFromFile();
    }
    
    /**
     * Finds the highest existing record ID and returns the next one.
     */
    
    public int getNextId() {
        int max = 0;
        for (int i = 0; i < records.size(); i++) {
            if (records.get(i).getRecordId() > max) {
                max = records.get(i).getRecordId();
            }
        }
        return max + 1;
    }
    
    /**
     * Adds a new record to the ArrayList and saves to the file.
     */
    
    public void addRecord(HealthRecord record) {
        records.add(record);
        saveToFile();
    }
    
    /**
     * Returns summaries for all stored records.
     */
    
    public String displayAll() {
        if (records.isEmpty()) {
            return "No records found.";
        }
        String result = "";
        for (int i = 0; i < records.size(); i++) {
            result = result + records.get(i).getSummary() + "\n";
        }
        return result;
    }
    
    /**
     * Searches the ArrayList for records matching the date.
     */
    
    public String searchByDate(String date) {
        String result = "";
        for (int i = 0; i < records.size(); i++) {
            if (records.get(i).getDate().equalsIgnoreCase(date)) {
                result = result + records.get(i).getSummary() + "\n";
            }
        }
        if (result.equals("")) {
            return "No records found for date: " + date;
        }
        return result;
    }
    
    /**
     * Deletes the record with the matching ID and saves the updated list to file.
     */
    
    public boolean deleteRecord(int id) {
        for (int i = 0; i < records.size(); i++) {
            if (records.get(i).getRecordId() == id) {
                records.remove(i);
                saveToFile();
                return true;
            }
        }
        return false;
    }
    
    /**
     * Writes the ArrayList of objects to a file.
     */
    
    public void saveToFile() {
        try {
            FileOutputStream fos = new FileOutputStream(fileName);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(records);
            oos.close();
            fos.close();
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }
    
    /**
     * Reads the saved ArrayList back from the file when the tracker starts.
     */
    
    @SuppressWarnings("unchecked")
    public void loadFromFile() {
        try {
            FileInputStream fis = new FileInputStream(fileName);
            ObjectInputStream ois = new ObjectInputStream(fis);
            records = (ArrayList<HealthRecord>) ois.readObject();
            ois.close();
            fis.close();
        } catch (IOException | ClassNotFoundException e) {
            records = new ArrayList<>();
        }
    }
}
