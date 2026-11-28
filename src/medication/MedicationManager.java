/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medication;

import java.util.ArrayList;

/**
 *
 * @author Rostyslav Kuznets
 */
public class MedicationManager {

    private ArrayList<Medication> medList;

    private MedicationManager() {
        medList = new ArrayList<>();
    }

    private static MedicationManager instance = new MedicationManager();

    public static MedicationManager getInstance() {
        return instance;
    }

    public ArrayList<Medication> getMedications() {
        return medList;
    }

    //add a medication to the list
    public void addMedication(Medication m) {
        medList.add(m);
    }
    
    //search by name
    public Medication searchMedication(String name){
        for (Medication m : medList){
            if (m.getName().equalsIgnoreCase(name)){
                return m;
            }
        }
        return null;
    }
    
    //delete by name
    public boolean deleteMedications(String name){
        Medication m = searchMedication(name);
        if (m != null){
            medList.remove(m);
            return true;
        }
        return false;
    }

}
