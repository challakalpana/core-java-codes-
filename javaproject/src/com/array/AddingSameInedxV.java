package com.array;

public class AddingSameInedxV {

	public static void main(String[] args) {
		int[] arr1 = { 1, 2, 3, 4, 5 };
		int[] arr2 = { 6, 7, 8, 9 };

		int max = arr1.length > arr2.length ? arr1.length : arr2.length;
		int min = arr1.length < arr2.length ? arr1.length : arr2.length;
		int[] c = new int[max];

		for (int i = 0; i < min; i++) {
			c[i] = arr1[i] + arr2[i];
			System.out.println(c[i]);
		}
		for (int j = min; j < max; j++) {

			c[j] = arr1[j];
			System.out.println(c[j]);
		}
		int max1 = 0;
		for (int i = 0; i < max; i++) {
			if (max1 < c[i]) {
				max1 = c[i];
			}
		}
		System.out.println("highest value is :" + max1);

	}

}
