package com.logicalstatement.loops;

import java.util.Scanner;
//WAP to print factors of a given number ..?
		//input : 6
		//output : 1 2 3 6
		//input : 100
		//output : 1 2 4 5 10 20 25 50 100
		//input : 9
		//output : 1 3 9
		//input : 12
		//output : 1 2 3 4 6 12
		//input : 28
		//output : 1 2 4 7 14 28

public class TestLPDemo7 {


		public static void main(String[] args) {
			System.out.println("main method strated !!");
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter a number to find factors : ");
			int n = sc.nextInt();// 6
			findFactors(n);
		}
		static void findFactors(int n) {
			// 6%1 --> 1)6(6 --> 0
			// 6%2 --> 2)6(3 --> 0
			// 6%3 --> 3)6(2 --> 0
			// 6%4 --> 4)6(1 --> 2
			// 6%5 --> 5)6(1 --> 1
			// 6%6 --> 6)6(1 --> 0
			for (int i = 1; i <= n / 2; i++) {
				if (n % i == 0) {
					System.out.print(i + " ");
				}
			}
			System.out.println(n);
		}
	}
