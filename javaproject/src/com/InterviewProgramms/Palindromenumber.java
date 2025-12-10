package com.InterviewProgramms;

import java.util.Scanner;

public class Palindromenumber {

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int temp = num, rev = 0;

        while (temp != 0) {
            int digit = temp % 10;
            rev = rev * 10 + digit;																			
            temp /= 10;
        }

        if (num == rev)
            System.out.println(num + " is a Palindrome number");
        else
            System.out.println(num + " is NOT a Palindrome number");
    }
}
