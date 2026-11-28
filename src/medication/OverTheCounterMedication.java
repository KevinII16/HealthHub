/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medication;

/**
 *
 * @author karle
 */
public class OverTheCounterMedication extends Medication {
    private int maxDailyDose;
    
    public OverTheCounterMedication(){
        super();
        maxDailyDose = 0;
    }
    
    public OverTheCounterMedication(String name, double dosage, String unit, String instructions, int maxDailyDose){
        super(name, dosage, unit, instructions);
        this.maxDailyDose = maxDailyDose;
    }
    
    public int getMaxDailyDose(){
        return maxDailyDose;
    }
    
    public void setMaxDailyDose(int maxDailyDose){
        this.maxDailyDose = maxDailyDose;
    }
    
    @Override
    public String getType(){
        return "Over the counter";
    }
    
    @Override
    public String toString(){
        return super.toString() + ", max daily dose: " + maxDailyDose;
    }
}
