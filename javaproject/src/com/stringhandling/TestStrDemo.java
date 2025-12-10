package com.stringhandling;

public class TestStrDemo {

	public static void main(String[] args) {
		String[] names= {"abhishek","gill","kohil","dube","srikanth","siraj","hardihe"};
		for(String name:names) {
			if(name.startsWith("s") || name.endsWith("i")) {
				System.out.println(name);
			}
		}
		System.out.println("Main method started");
		System.out.println("srikanth".startsWith("s"));
		System.out.println("srikanth".endsWith("h"));
		
		int [] n = {1,2,3,4};
		System.out.println(n);
		char [] ch= {'I','N','D','I'};
		System.out.println(ch);
		System.out.println(String.copyValueOf(ch).toLowerCase());
		
		
		String s1="kohili";
		String s2z="rohit";
		
	}

}
