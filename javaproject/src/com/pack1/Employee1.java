package com.pack1;

public class Employee1 {
	int empno;
	double sal;
	String name;
	int expereince;
	double annualsalary;
    double annualbonus;
    double totalannual;
	
	 {
		empno=123;
	    name="kalpi";
	    sal=5000.0;  
	    double annualsalary=sal*12;
	    double annualbonus=annualsalary*0.1;
	    double totalannual=annualbonus+annualsalary;
	    System.out.println("empno:"+empno);
	    System.out.println("name:"+name);
	    System.out.println("sal:"+sal);
	    System.out.println("annualsalary:"+annualsalary);
		System.out.println("annualbonus:"+annualbonus);
		System.out.println("totalannual:"+totalannual);
	    
	}
	
	public static void main(String[] args) {
		Employee1 k =new Employee1();
		
	}
}
