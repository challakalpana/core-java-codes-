/*package com.constructor;

import java.util.Scanner;

class FamilyMember1 {
    String name;
    String relation;
    int age;
    FamilyMember1(String name, String relation, int age) {
        this.name = name;
        this.relation = relation;
        this.age = age;
    }
    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Relation: " + relation);
        System.out.println("Age: " + age);
        System.out.println("----------------------");
    }
       public static void main(String[] args) {
    	   
        Scanner sc = new Scanner(System.in);

        // Taking input for first family member
        System.out.println("Enter details for first family member:");
        System.out.print("Name: ");
        String name1 = sc.nextLine();
        System.out.print("Relation: ");
        String relation1 = sc.nextLine();
        System.out.print("Age: ");
        int age1 = sc.nextInt();
        sc.nextLine(); 
        // Taking input for second family member
        System.out.println("Enter details for second family member:");
        System.out.print("Name: ");
        String name2 = sc.nextLine();
        System.out.print("Relation: ");
        String relation2 = sc.nextLine();
        System.out.print("Age: ");
        int age2 = sc.nextInt();
        FamilyMember1 F1 = new FamilyMember1(name1, relation1, age1);
        FamilyMember1 F2 = new FamilyMember1(name2, relation2, age2);

        // Displaying info
        System.out.println("\nFamily Members Info:");
        F1.displayInfo();
        F2.displayInfo();
       
   }
}*/