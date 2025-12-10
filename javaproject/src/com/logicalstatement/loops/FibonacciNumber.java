package com.logicalstatement.loops;

public class FibonacciNumber {

	public static void main(String[] args) {
		System.out.println("main mmethod stared");
		int sum=0;
		int n1=0;
		int n2 =1;
		
		for(int i=0;i<=100;i++) {
			n1=n2;
			n2=sum;
		    sum = n1 + n2;
			
			System.out.println("fibonacci sereies:"+n1);
		}

	}

}
