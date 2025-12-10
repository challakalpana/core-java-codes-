package com.array;

public class Oddandevencountinarray {

	public static void main(String[] args) {
		int arr[][]= {{1,5,2},{4,3,7},{9,6,8}};
		int oddcount=0;
		int evencount=0;
		
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
			if(arr[i][j]%2==0) {
				evencount++;
				
			}
			else {
				oddcount++;
				
			}
		}

	}
		System.out.println("even count:"+evencount);
		System.out.println("even count:"+oddcount);

}
}