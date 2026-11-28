/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medication;

/**
 *
 * @author Rostyslav Kuznets
 */
public class PrescriptionMedication extends Medication {

    private String prescribedBy;
    private String refillDate;

    public PrescriptionMedication() {
        super();
        prescribedBy = "";
        refillDate = "";
    }

    public PrescriptionMedication(String prescribedBy, String refillDate, String name, double dosage, String unit, String instructions) {
        super(name, dosage, unit, instructions);
        this.prescribedBy = prescribedBy;
        this.refillDate = refillDate;
    }

    public void setPrescribedBy(String prescribedBy) {
        this.prescribedBy = prescribedBy;
    }

    public void setRefillDate(String refillDate) {
        this.refillDate = refillDate;
    }

    public String getPrescribedBy() {
        return prescribedBy;
    }

    public String getRefillDate() {
        return refillDate;
    }
    
    @Override
    public String getType(){
        return "Prescription";
    }
    
    @Override
    public String toString(){
        return super.toString() + ", prescribed by: " + prescribedBy + ", refill date: " + refillDate;
    }

}
