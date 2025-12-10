package com.operator;

import java.util.Scanner;

public class Billpay {

	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the total bill amount:");
        double totalBill = scanner.nextDouble();

        System.out.println("Enter the tip percentage:");
        double tipPercentage = scanner.nextDouble();

        int tipAmount = 3000;
        double finalAmount = totalBill + tipAmount;
        int amountPerPerson =(int) (finalAmount) / 4;
        int remainingamount = (int) (finalAmount * 100) % 4;

       System.out.println("totalbill:"+totalBill);
       System.out.println("final Amount:"+finalAmount);
       System.out.println("amount per a person:"+amountPerPerson);
       System.out.println("remaining amount:"+remainingamount);
              
      }
}
