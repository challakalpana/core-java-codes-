package com.logicalstatement.loops;

public class IfTest4 {

	public static void main(String[] args) {
		System.out.println("divisible by 3");
		int i = 0;
		int count = 0;
		for (i = 1; i <= 100; i++) {
			if (i % 3 == 0) {
				count++;
				// System.out.println(i);
				// System.out.println(count);
			}

		}
		System.out.println(count);
	}
}
