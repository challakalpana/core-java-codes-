package com.array;

public class TestArray6 {

	public static void main(String[] args) {
		int[] num = { 1, 2, 3, 4, 5, 6, 7 };// 0 1 2 3 4 5 
	//  for (int i = num.length - 1; i >= 0; i--) { 
	//   System.out.print(num[i] + " ");//5 4 3 2 1 
	//  } 
	  // swapping with temp 
	  int temp = 0; 
	  int size = num.length;// 6 
	  for (int i = 0; i < size / 2; i++) { 
	   temp = num[size - 1 - i];// 5 4 3 
	   num[size - 1 - i] = num[i]; 
	   num[i] = temp; 
	  } 
	  for (int n : num) { 
	   System.out.print(n + " "); 
	  } 
	 } 
	} 
