package com.operator;

import java.util.Scanner;

public class TestOpDemo10 {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		System.out.println("enter a name:");
		String name1=sc.next();
		System.out.println("enter a  anthor name:");
		String name2=sc.next();
		String maxStr = name1.length() > name2.length() ? name1:name2;
		System.out.println("max String is :"+maxStr);
		
		
	}

}
