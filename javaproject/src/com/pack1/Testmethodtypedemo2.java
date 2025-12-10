package com.pack1;

public class Testmethodtypedemo2 {
	
	void addition (int a ,int b){
		System.out.println("addition of a and b:"+(a+b));
		
	}
	void Subtarction (float a ,float b){
		System.out.println("Subtarction of two numbers:"+(a-b));
		
	}
	void multiplication (int a ,int b){
		System.out.println("MULTIPLICATION of two numbers:"+(a*b));
		
	}
	void division (int a ,int b){
		System.out.println("division of two numbers:"+(a/b));
		
	}
	void modulus (int a ,int b){
		System.out.println("modulus of two numbers:"+(a%b));
		
	}
	void addition1 (float a ,float b){
		System.out.println("addition1 of two numbers:"+(a+b));
		
	}
	void subtraction1 (float a ,float b){
		System.out.println("subtraction1 of two numbers:"+(a-b));
		
	}
	void multiplication1 (float a ,float b){
		System.out.println("multiplication1 of two numbers:"+(a*b));
		
	}
	void division1 (float a ,float b){
		System.out.println("division1 of two numbers:"+(a/b));
		
	}
	void modulus1 (float i ,float j){
		System.out.println("modulus of two numbers:"+(i%j));
		
	}
	void addition (double a ,double b){
		System.out.println("addition of two numbers:"+(a+b));
	
	}
	

	public static void main(String[] args) {
		
		Testmethodtypedemo2 t1 = new Testmethodtypedemo2();
		t1.addition(45,76);
		t1.Subtarction(56,78);
		t1.multiplication(45,78);
		t1.division(13, 78);
		t1.modulus(67, 90);
		t1.addition1(459876098.09876543f,760987654.987654f);
		t1.Subtarction(56.787566f,78.555f);
		t1.multiplication1(45.09876f,78.098765f);
		t1.division1(13.0987654f, 78.0987654f);
		t1.modulus1(23347.987654f, 97.098765670f);
		t1.addition(67.98d,76.9764d);
		
		
		

	}

}
