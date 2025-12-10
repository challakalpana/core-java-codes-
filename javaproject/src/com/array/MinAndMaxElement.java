package com.array;

public class MinAndMaxElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = { 1, 2, 3, 4, 5 }; 
		  int min = arr[0];// 9 8 -6 -5 -15 
		  int max = arr[0];// 9 22 
		  for (int i = 0; i < arr.length; i++) { 
		   if (arr[i] > max) { 
		    max = arr[i]; 
		   } else if (arr[i] < min) { 
		    min = arr[i]; 
		   } 
		  } 
		//  for (int a : arr) { 
		//   if (a > max) { 
//		    max = a; 
		//   } else if (a < min) { 
//		    min = a; 
		//   } 
		//  } 
		  System.out.println("min value : " + min); 
		  System.out.println("max value : " + max); 
		 } 
		} 
		 
