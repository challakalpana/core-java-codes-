package com.langfun;
import java.util.Scanner;

public class Testmethoddemo9 {

	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        double mobilePrice = getMobilePrice(scanner);
	        int numberOfMonths = getNumberOfMonths(scanner);
	        double emi = calculateEMI(mobilePrice, numberOfMonths);
	        displayBillSummary(mobilePrice, numberOfMonths, emi);
	    }
	    private static double getMobilePrice(Scanner scanner) {
	        System.out.print("Enter the price of the mobile phone: ");
	        return scanner.nextDouble();
	    }

	    private static int getNumberOfMonths(Scanner scanner) {
	        System.out.print("Enter the number of months to pay EMI: ");
	        return scanner.nextInt();
	    }
	    
	    private static double calculateEMI(double mobilePrice, int numberOfMonths) {
	        return mobilePrice / numberOfMonths;
	    }
	    private static void displayBillSummary(double mobilePrice, int numberOfMonths, double emi) {
	        System.out.println("\nBill Summary:");
	        System.out.println("Mobile Price: ₹" + mobilePrice);
	        System.out.println("EMI Duration: " + numberOfMonths + " months");
	        System.out.printf("Monthly EMI: ₹%.2f%n", emi);
	    }
	}
	
