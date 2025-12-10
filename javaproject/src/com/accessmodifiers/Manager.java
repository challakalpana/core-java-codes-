package com.accessmodifiers;

public class Manager extends Employee {

	public static void main(String[] args) {

		Employee e= new Employee();
		e.setempname("Kalpana");
		e.setid(101);
		e.setsalary(2500.0);
		
		System.out.println("employee information");
		System.out.println("**************************");
		e.displayInfo();
		
		
		Manager m= new Manager();
		m.setempname("srinu");
		m.setid(102);
		m.setsalary(20000.0);
		
		
		System.out.println("**************************");
		System.out.println("manager information");
		System.out.println("**************************");
		m.displayInfo();
	
	}

}
