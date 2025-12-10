package com.oops;
import java.io.IOException;
import java.util.Scanner;
//Super parent Base
public class Loan {
		Scanner sc = new Scanner(System.in);
		double getCustomerSalary() {
			System.out.println("Enter your salary  : ");
			double salary = sc.nextDouble();
			return salary;
		}
		int getCustomerCibilScore() {
			System.out.println("Enter your cibiliscore : ");
			int cibil = sc.nextInt();
			return cibil;
		}
		int getAge() {
			System.out.println("Enter your age : ");
			int age = sc.nextInt();
			return age;
		}
		Object method1() throws Exception{
			return new Object();
		}
		Number getROI() {
			System.out.println("From Loan class");
			double roi = 6.5;
			return roi;
		}
		String getAddressDetails() {
			String address = "";
			System.out.println("Enter your flat number : ");
			String flatno = sc.next();
			System.out.println("Enter your plot details: ");
			String plot = sc.next();
			System.out.println("Enter your street details: ");
			String street = sc.next();
			System.out.println("Enter your city details: ");
			String city = sc.next();
			System.out.println("Enter your pincod details: ");
			long pin = sc.nextLong();
			address = "Flat no : " + flatno + " || plot :" + plot + " || street :" + street + " || city :" + city
					+ " || Pincode :" + pin;
			return address;
		}
	}


