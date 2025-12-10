package com.logicalstatement.loops;

import java.util.Scanner;

public class WhileTest2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number:");
		int num = sc.nextInt();
		int count = 0;
		
		while (num !=0) {
			int digit = num % 10;
			if(digit % 2 == 0) {
				count++;
			}
		num = num/10;
		
		}
		System.out.println("number of even digits:" + count);

	}

}