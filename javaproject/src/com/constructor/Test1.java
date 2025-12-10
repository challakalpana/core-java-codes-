package com.constructor;

public class Test1 {
	String name;
	int age;
	
	Test1(){
		
	}
	Test1(String name,int age){
		System.out.println("two arg");
		this.name = name;
		this.age =age;
		
	}
	void display(){
		System.out.println("enter a name");
		System.out.println("enter a age");
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		
	}

	
	class Test2 extends Test1{
		public static void main(String[] args) {
			System.out.println("Main method1 started");
			Test1 t = new Test1();
		    Test1 t1 = new Test1("kalpi",23);
			System.out.println("enter a name:"+t.name);
			System.out.println("enter a name:"+t.age);
			System.out.println("enter a name:"+t1.name);
			System.out.println("enter a name:"+t1.age);
			
			
		}
		
	}
}
