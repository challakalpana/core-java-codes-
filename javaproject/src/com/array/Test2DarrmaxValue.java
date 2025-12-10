package com.array;

public class Test2DarrmaxValue {

	public static void main(String[] args) {
		int[][]arr= {{1,2,3},{4,5,6},{7,6,8}};
		int max=0;
		int sum=0;
		/*
	    for(int j=0;j<a.length;j++) {
			
		
		int [] arr= a[j];
		int max=0;
		for(int i=0;i<arr.length;i++) {
			if(max<arr[i]) {
				max=arr[i];
			}
		}
		sum+=max;
		}
		System.out.println(sum);
		 */
		
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
				System.out.print(arr[i][j]+" ");
				if(arr[i][j]>max) {
				max=arr[i][j];
				}
			}
				sum=sum+max;
			System.out.print(" ");
			System.out.println("");
		    	
			}
		    System.out.println(" ");
		   // System.out.println(max);
			System.out.println(sum);
			
		}
	}

