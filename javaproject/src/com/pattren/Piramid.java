package com.pattren;

public class Piramid {

	public static void main(String[] args) {
		int n=7;
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n-i;j++) {
				System.out.print(" ");
				
			}
			for(int k=1;k<=i;k++) {
				System.out.print(" *");
			}
			System.out.println();
		}
	}

}/*
import java.util.Scanner;

public class Piramid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            // Left side spaces
            for (int j = i; j < n; j++) {
                System.out.print(" ");
            }
            // Left triangle
            for (int j = 1; j <= i; j++) {
                System.out.print(" "+"*");
            }
            // Middle spaces
            for (int j = 1; j <= (n - i) * 2; j++) {
                System.out.print(" ");
            }
            // Right triangle
            for (int j = 1; j <= i; j++) {
                System.out.print(" "+"*");
            }
            System.out.println();
        }
    }
}*/