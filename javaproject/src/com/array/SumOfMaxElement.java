package com.array;

public class SumOfMaxElement {

	public static void main(String[] args) {
        int[] arr = { 123, 456, 755, 334, 564 };
		int maxSum = 0;
        int element = 0;

        for (int num : arr) {
            int sum =digitSum(num);
            if (sum > maxSum) {
                maxSum = sum;
                element = num;
            }
        }

        System.out.println("largest sum: " + element);
    }

    static int digitSum(int num) {
        int sum = 0;
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        return sum;
    }
}
