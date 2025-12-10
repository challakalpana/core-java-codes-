package com.logicalstatement.loops;

	import java.util.Scanner;
	//Fibonacci series : 0 1 1 2 3 5 8 13 21 34
	public class TestLPDemo9 {
		public static void main(String[] args) {
			System.out.println("main method started ");
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter a number to proceed for Fibbonacci : ");
			int n = sc.nextInt();
			findFibonacci(n);
			System.out.println("main method ended ");
		}
		private static void findFibonacci(int n) {
			int n1 = 0;
			int n2 = 1;
			int n3 = 0;
			System.out.print(n1 + " " + n2 + " ");
			for (int i = 1; i <= n; i++) {
				n3 = n1 + n2;// 1
				System.out.print(n3 + " ");
				n1 = n2;
				n2 = n3;
			}
		}
	}
