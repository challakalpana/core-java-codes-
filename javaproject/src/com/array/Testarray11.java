package com.array;

public class Testarray11 {

	public static void main(String[] args) {
		int [][] n= {{10,20,30},{10,20,30},{40,50,60},{70,10,90},{90,20,60},{10,20,70}};
	//	System.out.println(n);
		for(int []n1:n) {
			for(int num:n1) {
				System.out.print(num+" ");
			}
			System.out.println();
		}

	}

}
