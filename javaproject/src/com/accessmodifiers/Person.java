package com.accessmodifiers;

class Person {
    private String name;
    private int age;
    private String address;

    // Getters and Setters (Encapsulation)
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
}

// Subclass Student
class Student extends Person {
    private String rollNumber;
    private String grade;

    public String getRollNumber() {
        return rollNumber;
    }
    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }
    
    public String getGrade() {
        return grade;
    }
    public void setGrade(String grade) {
        this.grade = grade;
    }

    public void displayDetails() {
        System.out.println("---- Student Details ----");
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Address: " + getAddress());
        System.out.println("Roll Number: " + getRollNumber());
        System.out.println("Grade: " + getGrade());
    }
}

// Subclass Teacher
class Teacher extends Person {
    private String employeeId;
    private String subject;

    public String getEmployeeId() {
        return employeeId;
    }
    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }
    
    public String getSubject() {
        return subject;
    }
    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void displayDetails() {
        System.out.println("---- Teacher Details ----");
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Address: " + getAddress());
        System.out.println("Employee ID: " + getEmployeeId());
        System.out.println("Subject: " + getSubject());
    }
}

