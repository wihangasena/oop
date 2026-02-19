/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalmain;

/**
 *
 * @author user
 */
public class Patient extends Person {

    private String patientID;
    private String admissionDate;
    private String illness;

    public Patient(String firstName, String lastName, int age, String id,
                   String patientID, String admissionDate, String illness) {
        super(firstName, lastName, age, id);
        this.patientID = patientID;
        this.admissionDate = admissionDate;
        this.illness = illness;
    }

    public String getAdmissionDate() {
        return admissionDate;
    }

    public String getIllness() {
        return illness;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Patient ID: " + patientID);
        System.out.println("Admission Date: " + admissionDate);
        System.out.println("Illness: " + illness);
        System.out.println("Name Character Count: " + characterCount());
        System.out.println("----------------------------");
    }
}

