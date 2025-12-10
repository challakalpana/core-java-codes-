package com.array;

public class All0areinendofarray {

	public static void main(String[] args) {
	    int temp=0;
		int [] arr= {1,0,2,0,3,0,4,0,5};
		
		for(int i=0;i<=arr.length;i++) {
			if(arr[i] !=0) {
				arr[temp]=arr[i];
				temp++;
			}
			
			for(int i1=temp;i1<=arr.length;i1++) {
				arr[i1]++;
			}
		}

	}

}
