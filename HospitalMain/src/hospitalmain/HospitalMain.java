/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hospitalmain;

/**
 *
 * @author user
 */
public class HospitalMain {

    public static void main(String[] args) {

        Hospital hospital = new Hospital();

        Doctor d1 = new Doctor("John", "Silva", 45, "D001", "DOC01", "Cardiology");
        Patient p1 = new Patient("Anne", "Perera", 30, "P001",
                "PAT01", "2024-02-10", "Fever");

        hospital.addDoctor(d1);
        hospital.admitPatient(p1);

        hospital.assignDoctor(p1, d1);

        hospital.displayAllInfo();
    }
}

