package com.langfun;

import java.util.Scanner;

public class Testmethoddemo6 {
	Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		Testmethoddemo6 t1 = new Testmethoddemo6();	
		System.out.println("main method started");
		int sum= t1.addition();
		System.out.println("sum of the two numbers:"+sum);
		int value =t1.subtraction();
		System.out.println("difference between two numbers:"+value);
		int product =t1.multiplication();
		System.out.println("product of two numbers:"+product);
		int value2 =t1.division();
		System.out.println("division of two numbers:"+value2);
	}
	int addition() {
		int sum=0;
		System.out.println("enter a a value:");
		int a =sc.nextInt();
		System.out.println("enter b value:");
		int b=sc.nextInt();
		sum = a+b;
		return sum;
	}
	int subtraction(){
		int value=0;
		System.out.println("enter a a value:");
		int a =sc.nextInt();
		System.out.println("enter b value:");
		int b=sc.nextInt();
		value = a-b;
		return value;
	}
	int multiplication(){
		int product=0;
		System.out.println("enter a a value:");
		int a =sc.nextInt();
		System.out.println("enter b value:");
		int b=sc.nextInt();
		product = a*b;
		return product;
	}
	int division(){
		int value2 =0;
		System.out.println("enter a a value:");
		int a =sc.nextInt();
		System.out.println("enter b value:");
		int b=sc.nextInt();
		value2 = a/b;
		return value2;	}
}