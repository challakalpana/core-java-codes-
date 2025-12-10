package com.logicalstatement.loops;
	
	import java.util.Scanner;
	// WAP to print factorial of a given number..?
	//4! --> 4*3*2*1 --> 24
	public class TestLPDemo10 {
		public static void main(String[] args) {
			System.out.println("main method started ");
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter a number :  ");
			int n = sc.nextInt();
			long fact = findFactorial(n);
			System.out.println("Factorial of a Given number is : " + fact);
			sc.close();
		}
		private static long findFactorial(int n) {
			long fact = 1;
			for (int i = 1; i <= n; i++) {
				fact = fact * i;
			}
			return fact;
		}
	}
	


