package com.logicalstatement.loops;

import java.util.Scanner;

public class Neonnumber {
   static boolean isNeon(int n) {
		boolean flag = false;
		int r = 0;
		String ns = Integer.toString(n);
		int temp = n;
		int sum=0;
		while(n!=0) {
			  r = n%10;
			  sum =sum +r;
		      n = n/10;		
		}
		if(temp == sum) {
			flag = true;
		}
		return flag;
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number:");
		int num1 = sc.nextInt();

		boolean status = isNeon(num1);

		if (status) {
			System.out.println("the given number is neon number");
		} else {
			System.out.println("the given number is not an neon number");
		}

	}

}


	


