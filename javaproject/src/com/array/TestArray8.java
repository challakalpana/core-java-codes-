package com.array;

import java.util.Scanner;

public class TestArray8 {

	public static void main(String[] args) {
		int sum = 0; 
	//  sum =sum + 5.5; 
	  sum += 5.5; 
	  System.out.println(sum); 
	  Scanner sc = new Scanner(System.in); 
	  System.out.println("Enter the size : "); 
	  int size = sc.nextInt();// 5 
	  int[] arr = new int[size]; 
	  System.out.println("Enter the elements : "); 
	  for (int i = 0; i < size; i++) { 
	   arr[i] = sc.nextInt();// 0 0 0 0 0 
	  } 
	  System.out.println("Representation"); 
	  for (int i = 0; i < size; i++) { 
	   if (arr[i] % 2 == 0) { 
	    System.out.println(arr[i]); 
	   } 
	  } 
	 } 
	} 
	 

