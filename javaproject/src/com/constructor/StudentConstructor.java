package com.constructor;

public class StudentConstructor {
           String name="kamu";
           int age=26;
           float grade=8.9f;
           //default constructor
           StudentConstructor(){
        	      
           }
        //   parameterized constructor
           StudentConstructor(String name,int age,float grade){
        	   this.name = name;
        	   this.age = age;
        	   this .grade = grade;
           }
           
          void display_Details(){
        	   System.out.println("Student name:"+name);
         	   System.out.println("Student age :"+age);
         	   System.out.println("student grade:"+grade);
           }
	public static void main(String[] args) {
		System.out.println("Main method started");
		StudentConstructor s= new StudentConstructor("kalpana",22,789);
		s.display_Details();
		/*System.out.println("Student name:"+s.name);
 	   System.out.println("Student age :"+s.age);
 	   System.out.println("student grade:"+s.grade);*/
		StudentConstructor s1= new StudentConstructor();
		s1.display_Details();

	}

}
