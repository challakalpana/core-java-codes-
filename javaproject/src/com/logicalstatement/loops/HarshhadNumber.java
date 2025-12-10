package com.logicalstatement.loops;

import java.util.Scanner;

public class HarshhadNumber {
	static boolean isHarshhadNumber(int n) {
		boolean flag = false;
		int r=0;
		int sum=0;
		while(n!=0) {
			 // n = n%10;
			  sum+=r%10;
		       r= n/10;
		      
		 System.out.println("harshad number:"+sum) ;    
		}
		if(n == sum) {
			flag = true;
		}
		return flag;
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number:");
		int num = sc.nextInt();
		
		boolean status =isHarshhadNumber(num);
		
		if(status) {
			System.out.println("the given number is Spy number");
		}
		else {
			System.out.println("the given number is not an spy number");
		}
		
	}

} 

