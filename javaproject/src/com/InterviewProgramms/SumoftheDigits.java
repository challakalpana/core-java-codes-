package com.InterviewProgramms;

public class SumoftheDigits {
	public static void main(String[] args) {

		System.out.println(SumoftheDigits(-125));

	}

	private static int SumoftheDigits(int i) {
		int num = 5;
		if (num < 0) {
			return -1;
		}
		int sum = 0;
		while (num > 0) {
			sum += num % 10;
			System.out.println("Num="+num+",num/10="+((float)num/10));
			System.out.println("Num=" + num);
			num /= 10;
		}
		return sum;
	}

}
