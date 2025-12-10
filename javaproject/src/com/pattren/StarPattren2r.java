package com.pattren;

public class StarPattren2r {

	public static void main(String[] args) {
		System.out.println("main method started");
		for(int i=1;i<=4;i++) {
			for(int j=4;j>=i;j--) {
				System.out.print("*"+" ");
			}
				System.out.println();
			}
		}

	}