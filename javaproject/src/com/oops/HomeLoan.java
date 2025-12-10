package com.oops;

import java.io.IOException;
//Child sub derived
public class HomeLoan extends Loan {
//	1) Method signature must be same.(method name + arguments)
//	Note : Method return type is not part of method signature.
//	2) Method return type must be the same until 1.5 version.
//	But,After the 1.5 version,Java introduced co-varient return types.
//	Note:1 - if the parent class method is returning primitive data type,
//	child class must return the same primitive data types even after 1.5 version.
//	co-varient return types not applicable for Primitives.
//	Note: 2 if the parent class method is returning Object data types,
//	child class can return same Object data type or
//	it's Child Type is the concept co-varient return types.
//	ex: P --> Number ----  C --> Number or Double or Integer or Float
//	ex: P --> String --- C --> String only because String class does not have any children
//	3) method scope should not be reduced.
//	CE : Cannot reduce the visibility of the inherited method from Loan
//	private < <default> < protected < public
//	If P - public 		---> C - public
//	If P - protected 	---> C - protected or public
//	If P - <default>    ---> C - default or protected or public
//	If P - private 		-->  C - we cannot override.
//4) If the Parent class method is private,
//	we cannot override it in child because private scope is within the class only.
//	Note: If the child class using @Override annotation then only compiler will give CE.
//	If the child class private method not using @Override then will consider that method as child class method only not overriding.
//	But, Even though we are not using @Override for public protected & default same methods from parent will consider as Overriding only.
//	@Overriding annotation is optional, it will be for Better readability.
//	5) if the Parent class method is final, we cannot override.
//	- Cannot override the final method from Loan
//	Note  : If the Parent class itself is final, all methods from that class also final.
//	And final classes we cannot extends, But final methods we can call in different classes.
	// If any class is final, all methods from that class are final
	// If any class is final, all variables from that class are not final.
//6 static methods we cannot override.
//	If Parent method is static, and child class same method is also static then will consider that as a method hiding.
//	
//	7) If the Parent class method throws any Exception, child class no need to throws the Exception
//	But, If the child class throws any Exception, Parent class must throws same Exception or it's Parent Exception
//	8) If the Parent class is abstract and parent class method is also abstract,
//	we must need to override that method in child  class.
//	child class also extended by another abstract class then
//	we can override implemented method as abstract also fine.
//	
	@Override
	Number method1() throws IOException {
		return 100;
	}
	@Override
	Number getROI() {
		System.out.println("From Homeloan class");
		double roi = 8.2;
		return roi;
	}
	public static void main(String[] args) {
		System.out.println("Welcome to Vcube Home Loan Banking ");
		Loan l1 = new Loan();
//		l1.getROI();
		HomeLoan hl = new HomeLoan();
		double salary = hl.getCustomerSalary();
		int cibilscore = hl.getCustomerCibilScore();
		int age = hl.getAge();
		if (salary >= 600000.00 && cibilscore >= 700 && age >= 25) {
			System.out.println("Congrtulations !! your loan got approved !");
			System.out.println("The Bank Rate Of interest is : " + hl.getROI());
			System.out.println("Enter your address details furthur communication ");
			String address = hl.getAddressDetails();
			System.out.println("********** Entered Address details ******");
			System.out.println(address);
		} else {
			System.out.println("Sorry !! Your loan got rejected ");
		}
	}
}
