/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author user
 */
public class Course {

    private String courseCode;
    private String courseName;
    private FacultyMember instructor;

    public Course(String courseCode, String courseName, FacultyMember instructor) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.instructor = instructor;
    }

    public void getCourseInfo() {
        System.out.println("Course: " + courseCode + " - " + courseName);
        System.out.println("Instructor: " + instructor.name);
    }
}

