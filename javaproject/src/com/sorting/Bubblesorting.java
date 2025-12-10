package com.sorting;

public class Bubblesorting {
	public static void main(String[] args) {
		int arr[] = { 40, 50, 60, 30, 20, 5, 6 };
		int temp = 0;

		System.out.println("Before sorting:");
		for (int a : arr) {
			System.out.println(a +"");
		}
		for (int i = 0; i < arr.length; i++) {
			boolean flag = false;
			for (int j = 0; j < arr.length-1-i; j++) {
				if (arr[j] > arr[j + 1]) {
					temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
					flag = true;
				}
			}
			
			if (!flag) {
				break;
			}
			
			System.out.println("After sorting:");
			for (int a : arr) {
				System.out.println(a +"");
		}

	}
}
}
/*
if (i ==0) {
	arr[i] = arr[i]+arr[i+1];
}
	else if (i == arr.length-1) {
			arr[i] = arr[i]+arr[i-1];
			//flag = true;
			
		}
		else {
			arr[i] = arr[i-1]+arr[i+1];
		}
		
		System.out.println("After sorting:");
		for (int a : arr) {
			System.out.println(a +"");
	}
	}
	
}

*/
