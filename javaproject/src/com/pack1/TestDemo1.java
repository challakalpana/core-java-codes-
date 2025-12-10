package com.pack1;
public class TestDemo1 {
	// Native methods do not specify a body
	native void method1();
	// static block
	static {
		System.out.println("Hello static !");
	}
	public static void main(String[] args) {
		System.out.println("main method started ");
		System.out.println("Hello main ");
		TestDemo1 t = new TestDemo1();
		// calling methods
		show();
		show();
		show();
		display();
//		t.method1();
		System.out.println("main method ended ");
	}
	// static method
	static void show() {
		int a = 10;
		System.out.println("Show your Payment receipts !");
		System.out.println("Show your Payment receipts !");
		System.out.println("Show your Payment receipts !");
	}
	// static method
	static void display() {
		System.out.println("Display your ID cards !");
		System.out.println("Display your ID cards !");
		System.out.println("Display your ID cards !");
	}
}

