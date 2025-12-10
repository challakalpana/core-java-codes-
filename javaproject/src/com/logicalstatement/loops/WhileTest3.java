package com.logicalstatement.loops;

import java.util.Scanner;

public class WhileTest3 {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
		System.out.println("enter a number:");
		int num = sc.nextInt();
		int smallest = 4;
		while (num !=0) {
			int digit = num % 10;
			if(digit < smallest) {
				smallest = digit ;
			}
		num = num/10;
		
		}
		
		System.out.println("smallest digit in a number:"+smallest);
}
}