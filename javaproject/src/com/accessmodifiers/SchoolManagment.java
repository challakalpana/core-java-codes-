package com.accessmodifiers;

public class SchoolManagment {
    public static void main(String[] args) {
        // Create Student Object
        Student s = new Student();
        s.setName("Rahul");
        s.setAge(15);
        s.setAddress("Hyderabad");
        s.setRollNumber("S101");
        s.setGrade("10th");

        // Create Teacher Object
        Teacher t = new Teacher();
        t.setName("Meena");
        t.setAge(35);
        t.setAddress("Kukatpally");
        t.setEmployeeId("T501");
        t.setSubject("Maths");

        // Display details
        s.displayDetails();
        System.out.println();
        t.displayDetails();
}
}
