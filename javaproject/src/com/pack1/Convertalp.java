package com.pack1;

import java.util.Scanner;

public class Convertalp {

	public static void main(String[] args) {
		

		        Scanner scanner = new Scanner(System.in);
		        System.out.print("Enter a character: ");
		        char inputChar = scanner.next().charAt(0);

		        // Check if the character is uppercase or lowercase
		        if (inputChar >= 65 && inputChar <= 90) 
		        { 
		        	// Uppercase range (A-Z)
		            char lowercaseChar = (char) (inputChar + 32); // Add 32 to convert to lowercase
		            System.out.println("The lowercase equivalent of '" + inputChar + "' is: " + lowercaseChar);
		        } 
		        else if (inputChar >= 97 && inputChar <= 122) 
		        { 
		        	// Lowercase range (a-z)
		            char uppercaseChar = (char) (inputChar - 32); // Subtract 32 to convert to uppercase
		            System.out.println("The uppercase equivalent of '" + inputChar + "' is: " + uppercaseChar);
		        } 
		        else 
		        {
		            System.out.println("Invalid input. Please enter an alphabetic character.");
		        }

		        scanner.close();
	}

}
