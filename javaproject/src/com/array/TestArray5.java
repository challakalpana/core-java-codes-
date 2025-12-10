package com.array;

public class TestArray5 {

	public static void main(String[] args) {
		
		String[] arr = { "Aditya", "Sai", "Hari", "Srinu", "Srikanth", "Sachin" }; 
	//  for (int i = 0; i < arr.length; i++) { 
	//   System.out.println(arr[i].toUpperCase()); 
	//  } 
	  for (String a : arr) { 
	   System.out.println(a.toUpperCase()); 
	  } 
	  System.out.println(""); 
	  String[] names = new String[5];// 0 1 2 3 4 
	  names[0] = "Kohli"; 
	  names[1] = "Rohit"; 
	  names[2] = "Rahul"; 
	  names[3] = "Dhoni"; 
	  names[4] = "Jadeja"; 
	  for (int i = 0; i < names.length; i++) { 
	   System.out.println(names[i]); 
	  } 
	 } 
	} 
	