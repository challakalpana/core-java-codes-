package com.constructor;

public class Manager {
	String Director;
	String hr;
	String teamlead;
	String Employee;
	String clerk;
	Manager(String Director,String hr,String teamlead,String Employee,String clerk){
		System.out.println("five arg constructor");
		this.Director=Director;
		this.hr = hr;
		this.teamlead = teamlead;
		this.Employee=Employee;
		this.clerk =clerk;
	}
	Manager(Manager m,String Employee,String clerk){
		System.out.println("two arg constructor");
		this.Director=m.Director;
		this.hr = m.hr;
		this.teamlead =m.Employee;
		this.Employee=Employee;
		this.clerk=clerk;
	}
	
	void display() {
		System.out.println("enter adirector:"+Director);
		System.out.println("enter a hr:"+hr);
		System.out.println("enter a teamlead:"+teamlead);
		System.out.println("enter a employee:"+Employee);
		System.out.println("enter a clerk:"+clerk);	
	}
	
	public static void main(String[] args) {
		System.out.println("main method started");
		Manager m = new Manager("Director","hr","teamm","employee","clerk");
		m.display();
		Manager m1 = new Manager(m,"abcd","dfgh");
		m1.display();

	}

}
