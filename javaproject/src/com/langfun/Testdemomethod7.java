package com.langfun;

import java.util.Scanner;

public class Testdemomethod7 {
	Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		Testdemomethod7 t2 = new Testdemomethod7();

		String value = t2.getcompanyname();
		System.out.println("company name:" + value);
		String value2 = t2.getgreeting();
		System.out.println(" greeting:" + value2);
		int fixedrate = t2.dailyfixedrate();
		System.out.println("fixed rate:" + fixedrate);
		int insurence = t2.getinsurence();
		System.out.println("insurence:" + insurence);
		int count = t2.cost(0);
		System.out.println("cost:" + count);

	}

	String getcompanyname() {
		String value = "vcube";
		return value;
	}

	String getgreeting() {
		System.out.println("Welocme to the company");
		return "Welocme to the company";
	}

	int dailyfixedrate() {
		int fixedrate = 150;
		System.out.println("fixed rate:" + fixedrate);
		return fixedrate;
	}

	int getinsurence() {
		int insurence = 500;
		System.out.println("");
		return insurence;
	}

	int cost(int days) {
		int count = days * dailyfixedrate();
		return days * dailyfixedrate();
	}

	{
		int finalbill = cost(0) + getinsurence();
	}
}
