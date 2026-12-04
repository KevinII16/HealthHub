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
public abstract class Medication implements Serializable {
    
    private String name;
    private double dosage;
    private String unit;
    private String instructions;
    
    public Medication(){
        
    }
    
    public Medication(String name, double dosage, String unit, String instructions){
        this.name = name;
        this.dosage = dosage;
        this.unit = unit;
        this.instructions = instructions;
    }
      
    public abstract String getType();
    
    //getters and setters
    public String getName(){
        return name;
    }

    public double getDosage() {
        return dosage;
    }

    public String getUnit() {
        return unit;
    }

    public String getInstructions() {
        return instructions;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDosage(double dosage) {
        this.dosage = dosage;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }
    
    @Override
    public String toString(){
        return "Medication: " + name + ", dosage: " + dosage + " " + unit + ", type: " + getType() + ", instructions: " + instructions;
    }
    
}
