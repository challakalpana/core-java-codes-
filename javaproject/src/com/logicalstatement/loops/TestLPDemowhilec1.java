package com.logicalstatement.loops;

import java.util.Scanner;

public class TestLPDemowhilec1 {

	public static void main(String[] args) {
		System.out.println("main method strated !!");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int n = sc.nextInt();
		int r=0;
		int sum = 0;
		
		while(n!=0) {
			r = n%10;
			n=n/10;
			sum = sum +r;	
		}
		System.out.println("sum of the given number:"+sum);

	}

}
