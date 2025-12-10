package com.constructor;

public class Animal {
	String name;
	String colour;
	
	public static void main(String[] args) {
         System.out.println("Main method started");
         
	}

}
	 class Dog extends Animal{

		public static void main(String[] args) {
	         System.out.println("Main method started");
	         Dog d = new Dog();
	         System.out.println(d.name);
	         System.out.println(d.colour);

		}
	}
