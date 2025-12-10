package com.array;

public class TestArray4 {
		public static void main(String[] args) { 
			  int[] marks = { 74, 48, 62, 64, 58, 62 }; 
			  int size = marks.length; 
			  double sum = 0; 
			  double avg = 0; 
			//  for (int i = 0; i < size; i++) { 
			//   sum = sum + marks[i]; 
			//  } 
			  for (int sm : marks) { 
			   sum += sm; 
			  } 
			  avg = sum / size; 
			  System.out.println("sum total marks : " + sum); 
			  System.out.println("Avg of all the marks : " + avg); 
			//  int[] n = new int[10]; 
			//  int[] arr = {}; 
			//  System.out.println(arr);// Address of the Object 
			// 
			//  int[] arr1 = { 10 }; 
			//  System.out.println(arr1);// Address of the Object 
			 } 
			} 
			 