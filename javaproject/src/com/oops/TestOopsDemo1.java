package com.oops;

public class TestOopsDemo1 {

	public static void main(String[] args) {
		Animal c1= new Cat();
		c1.method1();
		c1.walk();
		c1.eat();
		c1.sound();
		System.out.println("myaw myaw");
		c1.sleep();
		
		Animal d= new Dog();
		d.method1();
		d.walk();
		d.eat();
		d.sound();
	//	d.sleep();
		System.out.println("bow bow bow");
		
		
		Animal m= new Monkey();
		m.method1();
		m.walk();
		m.eat();
		m.sound();
	//	m.sleep();
		System.out.println("kchi kchi kchi kchi");
	
	}

}
