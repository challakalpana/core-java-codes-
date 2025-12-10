package com.miniproject;

import java.util.Random;
import java.util.Scanner;

public class Guessthenumber {
	
	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		Random n = new Random();
		int numberToGues=n.nextInt(10)+1;
		System.out.println("Number between 1 to 10");
		boolean playAgain =true;;
		
		while(playAgain) {
		      int attempts = 0;
		      while(attempts<3) {
		    	  int num =sc.nextInt();
		    	  if(num==numberToGues) {
						System.out.println("enter number is True");
						break;
					}
					else if(num<numberToGues)
					{
						System.out.println("enter number is Low");	
					}else {
					
				    System.out.println("enter number is high");
					}
		    	  attempts++;
			    }
		      System.out.println("do you want to repeat(yes/no)");
		      boolean status = sc.nextBoolean();	
			if(status) {
				playAgain=true;
			}
			else {
				playAgain=false;
			}
				
			System.out.println("Thank you for playing");
	    	
	    }
		
	}
}
	

