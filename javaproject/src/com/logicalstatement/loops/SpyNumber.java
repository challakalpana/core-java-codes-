package com.logicalstatement.loops;

import java.util.Scanner;

public class SpyNumber {

	static boolean isSpyNumber(int n) {
		boolean flag = false;
		int digit =0;
		int product = 1;
		int sum=0;
		int originalno=n;
		while(n!=0) {
			  digit = n%10;
			  sum +=digit;
			  product *=digit;
		      n = n/10;	
		      
		}
		if(sum == product) {
			flag = true;
		}
		return flag;
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number:");
		int num = sc.nextInt();
		
		boolean status =isSpyNumber(num);
		
		if(status) {
			System.out.println("the given number is Spy number");
		}
		else {
			System.out.println("the given number is not an spy number");
		}
		
	}

}