package com.logicalstatements;

import java.util.Scanner;

public class TestLSDemo7 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter jersy number");
		int jno = sc.nextInt();
		switch (jno) {
		case 1:
			System.out.println("msd");
			break;

		case 3:
			System.out.println("vrk");
			break;

		case 5:
			System.out.println("bhu");
			break;

		case 8:
			System.out.println("rhs");
			break;

		case 6:
			System.out.println("dhoni");
			break;
			default:
				System.out.println("invalid jesry number match:");
		}
	}

}
