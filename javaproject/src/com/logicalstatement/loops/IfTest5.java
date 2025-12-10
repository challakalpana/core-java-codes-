package com.logicalstatement.loops;

public class IfTest5 {

	public static void main(String[] args) {
		System.out.println("prime numbers are");
		int i = 0;
		int count = 0;
		for (i = 0; i <= 100; i++) {

			if (isPrime(i)) {
				count++;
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
			if (n % i == 0) { // --> 2)6(3 --> 0
				status = false;
				break;
			}
		}
		return status;
	}
}
