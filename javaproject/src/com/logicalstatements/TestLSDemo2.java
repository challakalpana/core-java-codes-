package com.logicalstatements;

import java.util.Scanner;

public class TestLSDemo2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int num =sc.nextInt();
		if(num>0) {
			System.out.println("The given number is positive:"+num);
			
		}
		else {
			System.out.println("the given number is negative:"+num);
		}
		System.out.println("Welcome");
		sc.close();

	}

}
