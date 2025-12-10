package com.operator;

import java.util.Scanner;

public class IsthePersonEligibleForDriving {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		System.out.println("enter your age:");
		int age=sc.nextInt();
		String eligibility=age > 18 ? "yes" :"no";
		
		System.out.println("is the person eligible for driving :"+eligibility);
	}

}
