package com.langfun;
class Address{
	int flat=234;
	String plot="abcd";
	String street="abcde";
	String city="tpkm";
	long pincode=523326;
	String state="andhra";
	String country="india";
}
public class Employee {
	int eid;
	String ename;
	long phone;
	int age;
	double salary;
	
	public static void main(String[] args) {
		System.out.println("main method started fromm employe");
		Employee e = new Employee();
		//a reference variable for a address class
		Address  a= new Address();
		//call by reference
		e.getEmployeeDetails(a);

	}
	Address getAddressDetails() {
		Address a = new Address();
		return (a);
	}
	void getEmployeeDetails(Address address) {
		System.out.println("EmployeeId:"+eid);
		System.out.println("Employee name:"+ename);
		System.out.println("Employee phone:"+phone);
		System.out.println("Employee age :"+age);
		
		System.out.println("************Address Details********");
		System.out.println("flat:");
		System.out.println("Employee name:"+ename);
		System.out.println("Employee phone:"+phone);
		System.out.println("Employee age :"+age);
	}

}
