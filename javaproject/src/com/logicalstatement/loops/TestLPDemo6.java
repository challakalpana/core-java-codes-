package com.logicalstatement.loops;
import java.util.Scanner;
//WAP to print math table..?
//-> looking for 7th
//up to where you want to print the table --> 20
//7 * 1 = 7
//7 * 2 = 14
//7 * 3 = 21
//--------
//--------
//7 * 20 = 140
public class TestLPDemo6 {
	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number to proceed :");
		int n = sc.nextInt();// 7
		System.out.println("Where you want to starts from ");
		int s = sc.nextInt();
		System.out.println("Enter a number up to where you want to print : ");
		int e = sc.nextInt();// 20
		for (int i = s; i <= e; i++) {
			System.out.println(n + " * " + i + " = " + (n * i));
		}
	}
}



