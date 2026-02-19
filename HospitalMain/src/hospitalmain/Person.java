/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalmain;

/**
 *
 * @author user
 */
public abstract class Person {

    private String firstName;
    private String lastName;
    private int age;
    private String id;

    public Person(String firstName, String lastName, int age, String id) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.id = id;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public int getAge() {
        return age;
    }

    public String getId() {
        return id;
    }

    public int characterCount() {
        return getFullName().length();
    }

    public void displayInfo() {
        System.out.println("Full Name: " + getFullName());
        System.out.println("Age: " + age);
        System.out.println("ID: " + id);
    }
}
