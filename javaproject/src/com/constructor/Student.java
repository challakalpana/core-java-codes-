package com.constructor;

public class Student {
	String name;
	int rollno;
	String course;
	
	Student(String name){
		System.out.println("one arg constructor");
		this.name=name;	
	}
	Student(String name,int rollno){
		System.out.println("two arg constructor");
		this.name=name;
		this.rollno=rollno;
	}
	Student(String name,int rollno,String course){
		System.out.println("three arg constructor");
		this.name=name;
		this.rollno=rollno;
		this.course=course;
		
	}
	void display() {
		System.out.println("enter a name:"+name);
		System.out.println("enter a rollno:"+rollno);
		System.out.println("enter a course:"+course);
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Student s = new Student("kalpi");
		Student s1 = new Student("kammu",7 );
		Student s2 = new Student("abhi",8,"java");
		s.display();
		s1.display();
		s2.display();
		System.out.println("main method ended");
		

	}

}
