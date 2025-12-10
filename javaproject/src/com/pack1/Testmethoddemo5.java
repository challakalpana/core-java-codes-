package com.pack1;

import java.util.Scanner;

public class Testmethoddemo5 {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
         System.out.println("main method started");
         System.out.println("can you please enter your full name:");
         String name = sc.next();
    	 System.out.println("can you please enter your age:");
    	 int age = sc.nextInt();
    	 System.out.println("can you please enter your height:");
    	 float height = sc.nextFloat();
    	 System.out.println("can you please enter your marks:");
    	 int marks = sc.nextInt();

         getNameInfo(name);
         getAgeInfo(age);
         getHeightInfo(height);
         getMarksInfo(marks);   
	 }
     static void getNameInfo(String name) {
         System.out.println("can you please enter your full name:"+name);
     }
     static void getAgeInfo(int age) {
    	 System.out.println("can you please enter your age:"+age);

     }
     static void getHeightInfo(float user) {
    	 System.out.println("can you please enter your height:"+user);
     }
     static void getMarksInfo(int user) {
    	 System.out.println("can you please enter your marks:"+user);
     }    
     }




//get age,height,marks,info