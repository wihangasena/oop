/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalmain;

/**
 *
 * @author user
 */
public class Doctor extends Person {

    private String doctorID;
    private String specialization;

    public Doctor(String firstName, String lastName, int age, String id,
                  String doctorID, String specialization) {
        super(firstName, lastName, age, id);
        this.doctorID = doctorID;
        this.specialization = specialization;
    }

    public String getSpecialization() {
        return specialization;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Doctor ID: " + doctorID);
        System.out.println("Specialization: " + specialization);
        System.out.println("Name Character Count: " + characterCount());
        System.out.println("----------------------------");
    }
}

