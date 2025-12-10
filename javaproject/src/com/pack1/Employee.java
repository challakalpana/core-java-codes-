package com.pack1;

public class Employee {

	public static void main(String[] args) {
		
		//com.pack1.Employee@79fc0f2f
		Employee e = new Employee();
		
		//com.pack1.Employee@50040f0c
		Employee e1 = new Employee();
	
		//com.pack1.Employee@2dda6444
		Employee e2 = new Employee();
		
	    Employee  e3=e;
	    Employee e4=e;
		
		e=null;
		
		System.out.println(e);
		System.out.println(e1);
		System.out.println(e2);
		System.out.println(e3);
		System.out.println(e4);
		// TODO Auto-generated method stub

	}

}
