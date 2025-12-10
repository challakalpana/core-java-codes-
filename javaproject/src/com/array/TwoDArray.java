package com.array;

public class TwoDArray {

	public static void main(String[] args) {
		int[][]arr= new int [3][4];
		//System.out.println(arr.length);
		//System.out.println(arr[0].length);
		arr[0][0]=101;
		arr[0][1]=102;
		arr[0][2]=103;
		arr[0][3]=104;
		arr[1][0]=104;
		arr[1][1]=105;
		arr[1][2]=106;
		arr[1][3]=106;
		arr[2][0]=107;
		arr[2][1]=108;
		arr[2][2]=109;
		arr[2][3]=106;
	
		System.out.println(arr.length);
		System.out.println(arr[0].length);

		
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
				System.out.println(arr[i][j]+"");
			}
			System.out.println("");
		}
	}

}
