package com.accessmodifiers;

public class Employee {
	
	private String empname;
	private int id;
	private double salary;
		
		public void setempname(String empname) {
			this.empname=empname;
		}
		
		
		public String getempname() {
			return empname;
			
		}
		
		public void setid(int id) {
			this.id=id;
		}
		public int getid() {
			return id;
		}
		
		public void setsalary(double salary) {
			this.salary=salary;
			
		}
		public double getsalary() {
			return salary;
			
		}
		
		void displayInfo() {
			System.out.println("employee name:"+empname);
			System.out.println("employee id:"+id);
			System.out.println("employee sakary:"+salary);
		}
		
	}

