package com.pattren;

public class StarPattreninspaces {

	public static void main(String[] args) {
     int num=1;
     int n = 4;
		for (int i = 1; i <= n; i++) {
			if (i % 2 != 0) {
                // print left to right
                for (int j = 1; j <= n; j++) {
                    System.out.print(num++ + " ");
                }
            } else {
                // print right to left
                int temp = num + n - 1;
                for (int j = 1; j <= n; j++) {
                    System.out.print(temp-- + " ");
                }
                num += n;
            }
            System.out.println();
        }
    }
}