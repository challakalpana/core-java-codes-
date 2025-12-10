package com.logicalstatements;

import java.util.Scanner;
//WAP to calculate numbers based on the given input from the console.
//ex: + --> addition
//ex: - --> subtraction
public class TestLSDemo9 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int a = sc.nextInt();
		System.out.println("Enter another number : ");
		int a1 = sc.nextInt();
		System.out.println("Enter a symbol to proceed like + - * % /");
		String symb = sc.next();
		double result = 0;
//		Cannot switch on a value of type double.
//		Only convertible int values, strings, char or enum variables are permitted
		switch (symb) {
		case "+" -> {
			System.out.println("addition ");
			result = a + a1;
		}
		case "-" -> {
			System.out.println("subtraction ");
			result = a - a1;
		}
		case "*" -> result = a * a1;
		case "/" -> result = a / a1;
		case "%" -> result = a % a1;
		default -> System.out.println("Invalid symbol to proceed !");
		}
		System.out.println("Result of the calculated values are : " + result);
//		switch (symb) {
//		case "+" -> System.out.println(a + a1);
//		case "-" -> System.out.println(a - a1);
//		case "*" -> System.out.println(a * a1);
//		case "/" -> System.out.println(a / a1);
//		case "%" -> System.out.println(a % a1);
//		default -> System.out.println("Invalid symbol to proceed !");
//
//		}
	}
}

