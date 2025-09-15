package com.mycompany.csc229_211review_lab02hw;

public class Student extends Person {
    // GPA field
    private double gpa;

    // We'll store address here since Person leaves it abstract
    private String address;

    // Constructor expected by DriverClass:
    // Accepts name and age as int, passes age to super as short
    public Student(String name, int age) {
        super(name, (short) age);
    }

    // Optional convenience constructor with address and gpa as well
    public Student(String name, int age, String address, double gpa) {
        super(name, (short) age);
        this.address = address;
        this.gpa = gpa;
    }

    // GPA getter
    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    // Address implementations
    @Override
    public String getAddress() {
        return address;
    }

    @Override
    public void setAddress(String address) {
        this.address = address;
    }

    // toString for formatting
    @Override
    public String toString() {
        return "Student{" +
                "name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", address='" + (address == null ? "N/A" : address) + '\'' +
                ", gpa=" + gpa +
                '}';
    }
}
