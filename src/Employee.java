public class Employee {
    // Employee Attributes
    private int id;
    private String name;
    private int age;
    private String gender;
    private String contact;
    private String department;
    private String designation;

    // Constructor
    public Employee(int id, String name,int age, String gender, String contact,String department, String designation) {


        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.contact = contact;
        this.department = department;
        this.designation = designation;
    }

    //Getters

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    // Display Employee Imformation
    public void displayInfo() {
    System.out.println("Employee ID: " + id);
    System.out.println("Name: " + name);
    System.out.println("Age: " + age);
    System.out.println("Gender: " + gender);
    System.out.println("Contact: " + contact);
    System.out.println("Department: " + department);
    System.out.println("Designation: " + designation);
    }
}
