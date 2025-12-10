package com.logicalstatement.loops;	
	import java.util.Scanner;
	public class TestLPDemo13 {
		public static void main(String[] args) {
			System.out.println("main method started ");
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter a number up to where you want to print:  ");
			int n = sc.nextInt();
			boolean status = isPrime(n);
			if (status) {
				System.out.println("The Given number is prime : ");
			} else {
				System.out.println("The Given number is not prime : ");
			}
		}
		static boolean isPrime(int n) {
			boolean status = true;
			if (n == 0 || n == 1) {
				return false;
			}
			for (int i = 2; i <= n / 2; i++) {
				if (n % i == 0) { // --> 2)6(3 --> 0
					status = false;
					break;
				}
			}
			return status;
		}
	}