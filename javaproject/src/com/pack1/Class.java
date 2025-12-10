package com.pack1;

public class Class {
	
	static {
		Class k =new Class();
	
		k.college();
		
		}
	public static void hello() {
		System.out.println("hello");
		
	}
	
	public static void hi() {
		hello();
		
	}
	
	public  void college1() {
		hi();
	}
		
		public  void college() {
		college1();
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
          System.out.println("hello main method");
          
          hello(); 
	}
}


	
