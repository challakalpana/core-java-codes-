package com.logicalstatement.loops;
		import java.util.Scanner;
		//WAP to print the factorial of a given number using recursion..?
		public class TestLPDemo11 {
			public static void main(String[] args) {
				System.out.println("main method started !");
				Scanner sc = new Scanner(System.in);
				System.out.println("Enter a number :  ");
				int n = sc.nextInt();
				long fact = findFactorial(n);
				System.out.println("Factorial of a Given number is : " + fact);
				sc.close();
			}
			private static long findFactorial(int n) {
				if (n == 0 || n == 1) {
					return 1;
				} else {
					return n * findFactorial(n - 1);
				}
			}
		}
