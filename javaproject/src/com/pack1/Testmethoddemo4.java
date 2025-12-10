package com.pack1;

import java.util.Scanner;

public class Testmethoddemo4 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Testmethoddemo4 testmethoddemo4 = new Testmethoddemo4();
		
	//	The constructor Scanner() is undefined
		//Scanner sc = new Scanner();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("can you please enter a number:");
		int a1 = sc.nextInt();
		System.out.println("can you please enter another  number:");
		int a2 = sc.nextInt();
		
		testmethoddemo4.addition(a1,a2);
		testmethoddemo4.subtraction(a1,a2);
		testmethoddemo4.multiplication(a1,a2);
		testmethoddemo4.division(a1,a2);
		testmethoddemo4.modulus(a1,a2);	
	}
	void addition(int a,int b) {
		System.out.println("addition of two numbers:"+(a+b));
	}
	void subtraction(int i,int j) {
		System.out.println("subtraction of two numbers:"+(i-j));
	}
	void multiplication(int n1,int n2) {
		System.out.println("multiplication of two numbers:"+n1*n2);
	}
	void division(int a,int b) {
		System.out.println("division of two numbers:"+a/b);
	}
	void modulus(int a,int b) {
		System.out.println("Modulus if two numbers:"+a%b);
	}
	
}
