package com.pack1;

public class CarRentals {
  
	String companyname() {
		return "infosis";
	}
	String welcomemessage() {
		return "welcome to our comany";
	}
	
	int dailyrentalrate() {
		return 1500;
	}
	int insurencefee() {
		return 500;
	}
	double basedays(int days) {
		return dailyrentalrate()*days;
	}
	double totalfees(int days) {
		return basedays(days)+insurencefee();
	}

	public static void main(String[] args) {
		CarRentals c=new CarRentals();
		System.out.println("company name:"+c.companyname());
		System.out.println("welcome message:"+c.welcomemessage());
		System.out.println("daily rental rate:"+c.dailyrentalrate());
		System.out.println("insurence fee:"+c.insurencefee());
		System.out.println("total fees:"+c.totalfees(5));
	
	}

}
