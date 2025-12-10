package com.array;

public class Armstrongnumberinarray {
    public static void main(String[] args) {
        int[] numbers = {5, 10, 153, 28, 142, 370, 8, 1634, 1856};
        System.out.println("Armstrong numbers:");
        findArmstrong(numbers);
    }

    public static void findArmstrong(int[] numbers) {
        for (int num : numbers) {
            if (isArmstrong(num)) {
                System.out.println(num);
            }
        }
    }

    public static boolean isArmstrong(int num) {
        String numStr = String.valueOf(num);
        int power = numStr.length();
        int sum = 0;
        int temp = num;

        while (temp > 0) {
            int digit = temp % 10;
            sum += (int) Math.pow(digit, power);
            temp /= 10;
        }

        return sum == num;
    }
}
