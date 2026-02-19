/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author user
 */
public abstract class AbstractPerson implements Person {

    protected String name;
    protected int age;

    public AbstractPerson(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public void getInfo() {
        System.out.println("Name: " + name + ", Age: " + age + ", Role: " + getRole());
    }

    public String personDetails() {
        return name + " " + age + " " + getRole();
    }
}

