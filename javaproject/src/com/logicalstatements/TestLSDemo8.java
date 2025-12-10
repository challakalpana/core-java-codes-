package com.logicalstatements;

import java.util.Scanner;

public class TestLSDemo8 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter t-shirt size");
		int t_size = sc.nextInt();
		//String day = sc.nextstring();
		System.out.println("your selected t-shirt size");
		switch (t_size) {
		case 36 -> System.out.println("small");

		case 38 -> System.out.println("sunday");

		case 40 -> System.out.println("large");

		case 42 -> System.out.println("xl");

		case 46 -> System.out.println("xs");

		default -> System.out.println("invalid t-shirt size");
		}
		/*switch(day) {
		case sun -> System.out.println("sunday");
		}*/
	}
	

}


