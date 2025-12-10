package com.logicalstatements;

import java.util.Scanner;

public class TestLSDemo3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age:");
		int age = sc.nextInt();
		System.out.println("are u indian...?");
		boolean areYouIndian =sc.nextBoolean();
		if (age>=18 && areYouIndian) {
			System.out.println("you are eligible for vote");
		}
		else {
			System.out.println("you are not eligible for vote");
		}
	}

}
