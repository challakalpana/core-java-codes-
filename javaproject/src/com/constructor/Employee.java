package com.constructor;

public class Employee {
	
	int eid;
	String ename;
	long phone;
	int age;
	
	Employee(){
		this(1);
	    System.out.println("no arg constructor");
	}
	
	Employee(int eid){
		this(10,"kammu");
		System.out.println("one arg constructor");
		
	}
	Employee(int eid,String ename){
		this(1,"ename",56784312343l);
		//this.eid=eid;
		//this.ename = ename;
		System.out.println("two arg constructor");
	}
	Employee(int eid,String ename,long phone){
		this(2,"abhilu",phone,06);
		System.out.println("three arg constructor");
		//this.eid = eid;
		//this.ename= ename;
		//this.phone=phone;	
	}
	Employee(int eid,String ename,long phone,int age){
		System.out.println("four arg constructor");
		this.eid = eid;
		this.ename= ename;
		this.phone=phone;
		this.age = age;
	}
	
	void display() {
		System.out.println("enter the eid:"+eid);
		System.out.println("enter the name:"+ename);
		System.out.println("enter the phone:"+phone);
		System.out.println("enter the employee age:"+age);
		System.out.println("****************************");
	}
	public static void main(String[] args) {
		System.out.println("main method started");
		Employee e = new Employee();
		e.display();
		Employee e2 = new Employee(1);
		e.display();
		Employee e3 = new Employee(1,"abhi");
		e.display();
		Employee e4 = new Employee(2,"kalpi",7093815678l);
		e.display();
		Employee e5 = new Employee(2,"chaitu",7093815678l,5);
		e.display();
		
	}
	
}
