package com.logicalstatements;

import java.util.Scanner;

public class TestLSDemo5 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your marks percentage");
		double marksP = sc.nextDouble();
		if(marksP>100||marksP <0) {
			System.out.println("Invalid marks percentage:");	
		}
		else if(marksP>=90) {
			System.out.println("Grade A");	
		}
		else if(marksP>=80) {
			System.out.println("Grade B");	
		}
		else if(marksP>=70) {
			System.out.println("Grade C:");	
		}
		else if(marksP>=60) {
			System.out.println("Grade D");	
		}
		else if(marksP>=35) {
			System.out.println("just pass ");	
		}
		else  {
			System.out.println("failed");	
		}
		

	}

}
