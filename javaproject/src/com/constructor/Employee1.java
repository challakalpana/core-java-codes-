package com.constructor;
public class Employee1 {
	int eid;
	String ename;
	long phone;
	int age;
	Employee1() {
		this("Unknown"); // Calling Current class one arg constructor
		System.out.println("no arg constructor called ");
	}
	Employee1(String ename) {
		this(1, "Unknown");// Calling two arg constructor in one arg constructor
		System.out.println("one arg constructor called !");
	}
	Employee1(int eid, String ename) {
		this(eid, ename, 111111111L, 18);
		System.out.println("Two arg constructor called !");
	}
	Employee1(int eid, String ename, long phone, int age) {
		System.out.println("Four arg constructor called !");
		this.eid = eid;
		this.ename = ename;
		this.phone = phone;
		this.age = age;
	}
	 
	public static void main(String[] args) {
		System.out.println("main method started !");
		Employee1 e = new Employee1();
		e.display();
		Employee1 e2 = new Employee1(2, "Sai", 8888888888L, 21);
		e2.display();
		Employee1 e3 = new Employee1(4, "Srikanth");
		e3.display();
		System.out.println("main method ended !");
		
	}
		public void display() {
			System.out.println("Employee ID : " + eid);
			System.out.println("Employee Name : " + ename);
			System.out.println("Employee Phone : " + phone);
			System.out.println("Employee age : " + age);
			System.out.println("****************");
		
	}
	}


