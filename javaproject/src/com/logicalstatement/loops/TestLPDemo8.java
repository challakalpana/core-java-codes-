package com.logicalstatement.loops;

//A perfect number is a positive integer that is equal to the sum of its positive divisors or factors,
//excluding itself. For instance,
//28 is a perfect number because the sum of its divisors (1, 2, 4, 7, and 14) is 28.
//6 is a perfect number because the sum if it's divisors (1,2 and 3) is 6.
//Perfect numbers are also known as "Complete Numbers" in number theory.
//ex: 6,28, 496 and 8128
import java.util.Scanner;
public class TestLPDemo8 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number to check perfect : ");
		int n = sc.nextInt();
		boolean status = isPerfect(n);
		if (status) {
			System.out.println("The Given number is perfect.");
		} else {
			System.out.println("The Given number is not perfect.");
		}
	}
	private static boolean isPerfect(int n) {
		boolean status = false;
		int sum = 0;
		for (int i = 1; i <= n / 2; i++) {
			if (n % i == 0) {
				sum = sum + i;// 1+2+3 = 6
			}
		}
		if (n == sum) {
			status = true;
		}
		return status;
	}
}





