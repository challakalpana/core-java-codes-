package com.array;

public class Addressofthepath {

	public static void main(String[] args) {
		Addressofthepath t = new Addressofthepath(); 
		  System.out.println(t);// 372f7a8d 
		  int a = 0x372f7a8d; 
		  System.out.println(t.hashCode());// 925858445 
		  System.out.println(a); 
		  int[] numbers = new int[4]; 
		  System.out.println(numbers);// 2f92e0f4 
		  int a1 = 0x2f92e0f4; 
		  System.out.println(numbers.hashCode());// 798154996 
		  System.out.println(a1); 
	}

}
