package com.logicalstatement.loops;

import java.util.Scanner;

public class IfTest2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a letter:");
		char ch= sc.next().charAt(0);
		 if (Character.isUpperCase(ch)) {
	            System.out.println("Lowercase: " + Character.toLowerCase(ch));
	        } else if (Character.isLowerCase(ch)) {
	            System.out.println("Uppercase: " + Character.toUpperCase(ch));
	        } else {
	            System.out.println("Invalid character");
	

	}

}
}
