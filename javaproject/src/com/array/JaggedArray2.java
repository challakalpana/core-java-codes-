package com.array;

public class JaggedArray2 {
	public static void main(String[] args) {
		int[][] n = new int[2][];
		n[0] = new int[2];
		n[1] = new int[2];
		n[0][0] = 5;
		n[0][1] = 6;
		n[1][0] = 8;
		n[1][1] = 9;
		
		System.out.println(n.length);
		System.out.println(n[0].length);

		
		for (int i = 0; i < n.length; i++) {
			for (int j = 0; j < n[i].length; j++) {
				System.out.println(n[i][j] +" ");
			}
			System.out.println(" ");

		}

	}
}