package com.oops;

import java.util.Scanner;

public class PersonalLoan extends Loan{
	
	static Scanner sc = new Scanner(System.in);
	void getPersonalLoanDocInfo() {
		System.out.println("Yes !! all documents have been submitted for personal loan !");
	}
	public static void main(String[] args) {
		System.out.println("Welcome to Vcube Personal Loan Banking ");
//		Can we store Parent Object into child reference ..? NO
//		Why because child extends Parent but Parent is not extending child
//		if child extends parent then only we can store child object into parent.
//		Note: Down-Casting is not possible in java directly but it is possible with Type Casting,
		PersonalLoan pl1 = (PersonalLoan) new Loan();
//		Child Object we can store it into Parent reference.
//      By using, child object, parent reference.
//		We can only Parent class functionalities.
		Loan l1 = new PersonalLoan();// Up-Casting --> Abstraction
		// Dynamic Dispatching
		System.out.println(l1.getROI());
//		By using Parent Object & parent reference
//		We can call only Parent class functionalities.
		Loan l = new Loan();
//		By using child object & child reference,
//		we can call both parent & child class functionalities.
		PersonalLoan pl = new PersonalLoan();
		double salary = pl.getCustomerSalary();
		int cibilscore = pl.getCustomerCibilScore();
		int age = pl.getAge();
		if (salary >= 900000.00 && cibilscore >= 750 && age >= 22) {
			System.out.println("Congratulations !! your loan got approved !");
			System.out.println("The Bank Rate Of interest is : " + pl.getROI());
			System.out.println("Enter your address details further communication ");
			String address = pl.getAddressDetails();
			System.out.println("********** Entered Address details ******");
			System.out.println(address);
			pl.getPersonalLoanDocInfo();
		} else {
			System.out.println("Sorry !! Your loan got rejected ");
		}
	}
}


