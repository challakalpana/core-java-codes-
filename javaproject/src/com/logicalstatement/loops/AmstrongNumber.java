package com.logicalstatement.loops;

import java.util.Scanner;

public class AmstrongNumber {
	static boolean isArmstrong(int n) {
		boolean flag = false;
		int r =0;
		String ns = Integer.toString(n);
		int digitCount = ns.length();
		int temp = n;
		int sump=0;
		while(n!=0) {
			  r = n%10;
			  sump =sump +r*r*r;
		      n = n/10;
			
		}
		if(temp == sump) {
			flag = true;
		}
		return flag;
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number:");
		int num = sc.nextInt();
		
		boolean status =isArmstrong(num);
		
		if(status) {
			System.out.println("the given number is armstrong number");
		}
		else {
			System.out.println("the given number is not an armstrong number");
		}
		
	}

}
