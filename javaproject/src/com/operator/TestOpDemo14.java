package com.operator;
class Animal{
	
}

class Dog extends Animal{
	
}
public class TestOpDemo14 {

	public static void main(String[] args) {
		System.out.println("main method started !!");
		Animal a = new Animal();
		Dog d = new Dog();
		System.out.println(a instanceof Animal);
		System.out.println(d instanceof Dog);
		System.out.println(d instanceof Animal);
		System.out.println(a instanceof Dog);
		
	}

}
