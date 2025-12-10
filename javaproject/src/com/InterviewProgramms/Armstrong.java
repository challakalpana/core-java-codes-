package com.InterviewProgramms;

import java.util.Scanner;

public class Armstrong {
	public static void main(String[] args) {
//		int number = 371, originalNumber, remainder, result = 0;
//		originalNumber = number;
//		while (originalNumber != 0) {
//			remainder = originalNumber % 10;
//			result += Math.pow(remainder, 3);
//			originalNumber /= 10;
//		}
//		if (result == number)
//			System.out.println(number + " is an Armstrong number.");
//		else
//			System.out.println(number + " is not an Armstrong number.");
		
	Scanner sc = new Scanner(System.in);
	System.out.println("enter a number");
	int num=sc.nextInt();
	
	int original=num;
	int sum=0;

	
	while(num>0)
	{
		int digit=num%10;
		sum=digit*digit*digit;
		num=num/10;
				
	}
	if(sum==original) {
		System.out.println("given number is arm strong");
	}
	else
	{
		System.out.println("given number is not arm strong");	
	}
	
	}
}
