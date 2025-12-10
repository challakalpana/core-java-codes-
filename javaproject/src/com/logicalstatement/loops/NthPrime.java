package com.logicalstatement.loops;


public class NthPrime {
	public static void main(String[] args) {
		System.out.println("main method started");
		System.out.println("nth prime number");
		int i = 0;
		//int count = 0;
		for (i = 0; i <= 100; i++) {

			if (isPrime(i)) {
				//count++;
				
				System.out.println(i);
			}
		}
	}
	
	static boolean isPrime(int n) {
		boolean status = true;
		if (n == 0 || n == 1) {
			return false;
		}
		for (int i = 2; i <= n / 2; i++) {
			if (n % i == 0) { 
				status = false;
				break;
			}
		}
		return status;
	}
}