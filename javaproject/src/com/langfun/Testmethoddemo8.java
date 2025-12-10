package com.langfun;

import java.util.Scanner;

public class Testmethoddemo8 {
	Scanner sc =new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("main method started");
		Testmethoddemo8 t3=new Testmethoddemo8();
		double sal=t3.empSalaryInfo();
		double bouns =t3.empBounsInfo();
		double totalsalary = sal+bouns;
		System.out.println("total salary:"+totalsalary);
		
	}
	double empSalaryInfo()
	{
		System.out.println("enter salary info:");
		double sal =sc.nextDouble();
		return sal;
	}
	double empBounsInfo()
	{
		System.out.println("enter bouns info:");
		double bouns =sc.nextDouble();
		return bouns;
	}

}
