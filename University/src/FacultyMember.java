/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author user
 */
public class FacultyMember extends AbstractPerson {

    private String employeeID;

    public FacultyMember(String name, int age, String employeeID) {
        super(name, age);
        this.employeeID = employeeID;
    }

    @Override
    public String getRole() {
        return "Faculty Member";
    }

    public String getEmployeeID() {
        return employeeID;
    }
}
