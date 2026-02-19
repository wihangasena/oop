/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalmain;

/**
 *
 * @author user
 */
import java.util.ArrayList;

public class Hospital {

    private ArrayList<Patient> patients = new ArrayList<>();
    private ArrayList<Doctor> doctors = new ArrayList<>();

    public void admitPatient(Patient patient) {
        patients.add(patient);
    }

    public void addDoctor(Doctor doctor) {
        doctors.add(doctor);
    }

    public void assignDoctor(Patient patient, Doctor doctor) {
        System.out.println("Doctor " + doctor.getFullName() +
                " assigned to patient " + patient.getFullName());
    }

    public void displayAllInfo() {
        System.out.println("=== Doctors ===");
        for (Doctor d : doctors) {
            d.displayInfo();
        }

        System.out.println("=== Patients ===");
        for (Patient p : patients) {
            p.displayInfo();
        }
    }
}
