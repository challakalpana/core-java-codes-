package com.array;

public class Additionoftwoarrays {

	public static void main(String[] args) {

		int[][] arr = { { 1, 2 }, { 3, 4 }, { 5, 6 } };//1 2    1 2
		                                               //3 4    3 4
		int[][] arr1 = { { 1, 2 }, { 3, 4 } };         //5 6
		int[][]sum= new int[arr.length][arr1.length];
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr1.length; j++) {
				if (i < arr1.length) {
					sum[i][j]=arr[i][j]+arr1[i][j];
				}else {
					sum[i][j]=arr[i][j];
				}
			}
		}
				for (int i = 0; i < sum.length; i++) {
					for (int j = 0; j < sum[i].length; j++) {	
		           System.out.print(sum[i][j]+" ");
			}
					System.out.println();
		}
	}

	}



