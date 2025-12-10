package com.pack1;
public class TestDemo2 {
	
	static int a ;
	int b = 20;
	{
		System.out.println("instance block ");
	}
	static {
		System.out.println("static block ");
	}
	public static void main(String[] args) {
		System.out.println("main method started ");
		TestDemo2 t2 = new TestDemo2();
		a=100;
	}
}




