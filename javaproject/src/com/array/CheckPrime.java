package com.array;

public class CheckPrime {

	public static void main(String[] args) {
		int[] num = { 1,2,3,4,5,6,7,8,9,11,23};
		
		//int size = num.length;
		for (int i = 0; i <= num.length; i++) {
			if (checkPrime(i)) {
				System.out.print(i + " ");
			}
		}
		
	}
	
	
	static boolean checkPrime(int n) {
		boolean status = true;
		if (n == 0 || n == 1) {
			return false;
		}
		for (int i = 2; i <= n / 2; i++) {
			if (n % i == 0) {
				status = false;
				break;
			}
		}
		return status;
	}
}
