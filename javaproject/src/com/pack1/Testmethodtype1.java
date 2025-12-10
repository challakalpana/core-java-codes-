package com.pack1;

public class Testmethodtype1 {
	
	void addition() {
		int a =10;
		int b=30;
		System.out.println("addition of a and b:"+ (a+b));
	}
	
	void multiplication() {
		int a =10;
		int b=30;
		System.out.println("multiplication of a and b:"+a*b);
	}
	
	void subtraction() {
		int a =10;
		int b=30;
		 System.out.println("subtraction of a and b"+ (a-b));
	}
	
	void division() {
		int a =10;
		int b=30;
		System.out.println("division of a and b:"+ a/b);
	}
	
	void modules() {
		int a =10;
		int b=30;
		System.out.println("modules of a and b:"+a%b);
	}

	public static void main(String[] args) {
		Testmethodtype1 t1 = new Testmethodtype1();
		t1.addition();
		t1.subtraction();
		t1.multiplication();
		t1.division();
		t1.modules();
	}

}
