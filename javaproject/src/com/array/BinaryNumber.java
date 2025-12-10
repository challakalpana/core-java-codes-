package com.array;

public class BinaryNumber {

	public static void main(String[] args) {
		int[] array = {8,14,6,9,4};
		for(Integer num:array) {
			System.out.println("binary representation:"+num+":"+Integer.toBinaryString(num));
		}

	}

}
