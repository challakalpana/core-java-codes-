package com.logicalstatements;

public class TestLSDemo4 {

	public static void main(String[] args) {
		int a =30;
		int b=42;
		int c= 67;
		if(a>b && a>c) {
			System.out.println("a is big");
			
		}
		else if(b>c && b>a) {
			System.out.println("b is big");
			
		}
		else{
			System.out.println("c is big");
			
		}
	}

}
