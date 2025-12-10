package com.array;

public class Checkprimewith1after1 {
	public static void main(String[] args) {
		int a = 1317159;
		int b = a;
		int c = a;
		int d = a;
		while (a != 0) {
			int k = a % 10;
			a = a / 10;

			if (isprime(k)) {
				System.out.println(k);
			}
		}
		while (b != 0) {
			int k = b % 100;
			b = b / 100;

			if (isprime(k)) {
				System.out.println(k);
			}
		}
		while (c != 0) {
			int k = c % 1000;
			c = c / 1000;

			if (isprime(k)) {
				System.out.println(k);
			}
		}
		while (d != 0) {
			int k = d % 10000;
			d = d / 10000;

			if (isprime(k)) {
				System.out.println(k);
			}
		}
	}

	private static boolean isprime(int n) {
		boolean flag = true;
		if (n == 0 || n == 1) {
			flag = false;
		} else {
			for (int i = 2; i <= n / 2; i++) {
				if (n % i == 0) {
					flag = false;
				}
			}
		}
		return flag;
	}
}