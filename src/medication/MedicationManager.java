/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medication;

import java.io.*;
import java.util.ArrayList;

/**
 *
 * @author Rostyslav Kuznets
 */
public class MedicationManager {

    //ArrayList that holds every medication user adds
    private ArrayList<Medication> medList;
    private final String FILE_NAME = "medications.dat";

    private ArrayList<MedicationSchedule> scheduleList;
    private final String SCHEDULE_FILE = "schedules.dat";

    //one and only medication manager and also loads saved data
    private MedicationManager() {
        medList = new ArrayList<>();
        scheduleList = new ArrayList<>();
        loadFromFile();
        loadSchedules();
    }

    //singleton like Wordlist example from class
    private static MedicationManager instance = new MedicationManager();

    public static MedicationManager getInstance() {
        return instance;
    }

    //return the list to fill the table
    public ArrayList<Medication> getMedications() {
        return medList;
    }

    //add a medication to the list
    public void addMedication(Medication m) {
        medList.add(m);
        saveToFile();
    }

    //search by name
    public Medication searchMedication(String name) {
        for (Medication m : medList) {
            if (m.getName().equalsIgnoreCase(name)) {
                return m;
            }
        }
        return null;
    }

    //delete by name and save
    public boolean deleteMedication(String name) {
        Medication m = searchMedication(name);
        if (m != null) {
            medList.remove(m);
            saveToFile();
            return true;
        }
        return false;
    }

    //write the whole ArrayList to a file
    public void saveToFile() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeObject(medList);
        } catch (IOException e) {
            System.out.println("Error saving medications: " + e.getMessage());
        }
    }

    //read the ArrayList back from the file if it exists
    @SuppressWarnings("unchecked")
    public void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return; //nothing saved yet
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            medList = (ArrayList<Medication>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading medications: " + e.getMessage());
        }
    }

    public ArrayList<MedicationSchedule> getSchedules() {
        return scheduleList;
    }

    public void addSchedule(MedicationSchedule s) {
        scheduleList.add(s);
        saveSchedules();
    }

    public void deleteSchedule(int index) {
        scheduleList.remove(index);
        saveSchedules();
    }

    public void saveSchedules() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(SCHEDULE_FILE))) {
            out.writeObject(scheduleList);
        } catch (IOException e) {
            System.out.println("Error saving schedules: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void loadSchedules() {
        File file = new File(SCHEDULE_FILE);
        if (!file.exists()) {
            return;
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            scheduleList = (ArrayList<MedicationSchedule>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading schedules: " + e.getMessage());
        }
    }
}
