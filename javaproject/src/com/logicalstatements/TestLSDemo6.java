package com.logicalstatements;
import java.util.Scanner;
public class TestLSDemo6 {
	public static void main(String[] args) {
		System.out.println("Welcome to Vcube Matrimonial Site ");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your salary & Assets :");
		double salary = sc.nextDouble();
		System.out.println("Enter your assets : ");
		double assets = sc.nextDouble();
		if (salary >= 2500000.00 && assets >= 50000000.00) {
			System.out.println("Okay !! We can proceed further ");
			System.out.println("Enter your name : ");
			sc.nextLine();
			String name = sc.nextLine();
			System.out.println("Name of the Person : " + name);
			System.out.println("Enter your age : ");
			int age = sc.nextInt();
			if (age >= 25 && age <= 28) {
				System.out.println("Good !! We can think about it and proceed further!");
				System.out.println("Enter your height ");
				float height = sc.nextFloat();
				if (height >= 5.6 && height <= 6.2) {
					System.out.println("Great !! ");
					System.out.println("Enter your weight : ");
					double weight = sc.nextDouble();
					if (weight <= 68 && weight >= 60) {
						System.out.println("We are good to go, we have few more questions to ask !");
						
						System.out.println("Do you have siblings ..? ");
						boolean sibStatus = sc.nextBoolean();
						
						if(!sibStatus) {
							System.out.println("Thanks god !! We will get back to you soon ");
						}else {
							System.out.println("Oh my god !! ");
						}
						
						
					} else {
						System.out.println("Looks like your not healthy, your profile is not matching ");
					}
				} else {
					System.out.println("You are too short or too long !");
				}
			} else {
				System.out.println("Your age is not matching with our profile !");
			}
		} else {
			System.out.println("Sorry, You are not fit for this match !!");
		}
		sc.close();
	}
}

