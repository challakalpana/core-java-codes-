package com.array;

import java.util.Scanner;

public class Testarray10 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter athe size of the array:");
		int size = sc.nextInt();
		int[] numbers = new int[size];
		System.out.println("enter the element");
		for (int i = 0; i < size; i++) {
			boolean status = true;
			if (numbers[i] == 0 || numbers[i] == 1) {
				
				status = false;
			}
			for (int j = 2; j < numbers[i]; j++) {
				if (numbers[i] % j == 0) {
					status = false;
					break;

				}
			}

			if (status) {
				System.out.println(numbers[i]);
			}

		}

	}

}