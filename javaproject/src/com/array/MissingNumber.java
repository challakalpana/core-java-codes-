package com.array;

public class MissingNumber {

	public static void main(String[] args) {
		int[] arr = { 2, 1, 2, 3, 4, 6 };
		int sum = 0;
		int sum1 = 0;
	//	String s=String((int) 10000);
		int repeatedElement = 0;
		int[] a = new int[arr.length];
		
		
		for (int i = 0; i < arr.length - 1; i++) {
		    if (arr[i]+1- arr[i] > 1) {
		        int missingValue = arr[i] + 1;
		        System.out.println("Missing value: " + missingValue);
		    }
		}

		for (int i = 0; i < arr.length; i++) {
			sum = sum + arr[i];
			for (int j = 0; j < arr.length; j++) {
				if (arr[i] == arr[j] && i!=j) {
					repeatedElement = arr[i];
				}
			}
		}
		for (int i = 1; i <= 6; i++) {
			sum1 += i;
		}
		System.out.println("array sum "+sum+ " original"+" "+sum1);
		System.out.println(repeatedElement);
		
	}

}


