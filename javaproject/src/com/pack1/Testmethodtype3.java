package com.pack1;
public class Testmethodtype3 {
	public static void main(String[] args) {
		Testmethodtype3 t3 = new Testmethodtype3();
		// called instance method with object reference variable with no values
		t3.addition();
		// called by value
		t3.addition(10, 20);// parameter values
	}
	void addition() {
		System.out.println("addition method called !");
	}
	// arguments
	void addition(int a, int b) {
		System.out.println("addition method called with a and b ");
		int sum = a + b;
		System.out.println(sum);
		subtraction(sum);
	}
	void subtraction(int a) {
		System.out.println(a - 10);
	}
}