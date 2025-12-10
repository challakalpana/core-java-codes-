package com.logicalstatement.loops;
///WAP to swap numbers using temp & without using temp..?
public class TestLPDemo5 {
	public static void main(String[] args) {
		int a = 10;
		int b = 20;
		a = a + b;// 30
		b = a - b;// 10
		a = a - b;// 20
		System.out.println("A value : " + a);
		System.out.println("B value : " + b);
	}
}
