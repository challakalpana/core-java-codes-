package com.operator;

import java.util.Scanner;

public class MaxNumberFromGivenNumber {

	public static void main(String[] args) {
           Scanner sc = new Scanner(System.in);
           
           System.out.println("enter a number:");
           int a =sc.nextInt(); 
           
           
           System.out.println("enter b number:");
           int b =sc.nextInt(); 
           
           int max = 0;
           max = a>b ? a:b;
           
           
           System.out.println("Max number from given number:"+max);
	}

}
