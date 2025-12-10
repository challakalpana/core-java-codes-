package com.InterviewProgramms;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str=sc.next();
		boolean ispalindrome=true;
	//	String rev=StringBuilder(str).reverse().toString();
		for(int i=0,j=str.length()-1;i<j;i++,j--) {
		
				if(str.charAt(i)!=str.charAt(j)) {
					 ispalindrome = false;
					break;
				}
			}
	
		if(ispalindrome) {
			System.out.println("isa palindrome");
		}
			else {
				System.out.println("isa NOT palindrome");
			}
	}
}

	
