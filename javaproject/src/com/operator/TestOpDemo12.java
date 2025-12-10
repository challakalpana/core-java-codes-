package com.operator;

public class TestOpDemo12 {

	public static void main(String[] args) {
		int a = 40;
		int b = 43;
		int c = 34;
		int max = (a > b) ? (a > c ? a : c) : (b > c ? b : c);
		System.out.println("max:" + max);
		int  max2=(a>b)?(a >c ? a : c) : (b > c ? b : c);
		System.out.println("max2:" + max2);
		int  min2=(a<b)?(a <c ? a : c) : (b < c ? b : c);
		System.out.println("min2:" + min2);
	}

}

