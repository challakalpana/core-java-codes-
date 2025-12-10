package com.logicalstatement.loops;

	// WAP to print prime numbers from 0 to n ..?
	//Prime numbers are natural numbers greater than 1 that have exactly
	//two distinct positive factors: 1 and the number itself.
	//This means they cannot be divided evenly by any other numbers.
	//Examples of prime numbers include 2, 3, 5, 7, 11, and so on.
	import java.util.Scanner;
	public class TestLPDemo12 {
		public static void main(String[] args) {
			System.out.println("main method started !");
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter a number up to where you want to print:  ");
			int n = sc.nextInt();
			for (int i = 1; i <= n; i++) {
				if (checkPrime(i)) {
					System.out.print(i + " ");
				}
			}
		}
		static boolean checkPrime(int n) {
			boolean status = true;
			if (n == 0 || n == 1) {
				return false;
			}
			for (int i = 2; i <= n/2; i++) {
				if (n % i == 0) {   //--> 2)6(3 --> 0
					status = false;
					break;
				}
			}
			return status;
		}
	}