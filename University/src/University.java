/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */


/**
 *
 * @author user
 */
import java.util.ArrayList;

public class University {

    private ArrayList<Student> students = new ArrayList<>();
    private ArrayList<FacultyMember> facultyMembers = new ArrayList<>();
    private ArrayList<Course> courses = new ArrayList<>();

    public void enrollStudent(Student s) {
        students.add(s);
    }

    public void hireFaculty(FacultyMember f) {
        facultyMembers.add(f);
    }

    public void registerCourse(Course c) {
        courses.add(c);
    }

    public int characterCount(String text) {
        return text.length();
    }

    public static void main(String[] args) {

        University uni = new University();

        Student s1 = new Student("Kasun", 22, "S001");
        FacultyMember f1 = new FacultyMember("Dr. Silva", 45, "F101");

        Course c1 = new Course("CS101", "OOP", f1);

        uni.enrollStudent(s1);
        uni.hireFaculty(f1);
        uni.registerCourse(c1);

        s1.getInfo();
        f1.getInfo();

        String details = s1.personDetails();
        System.out.println("Character Count: " + uni.characterCount(details));

        c1.getCourseInfo();
    }
}

