package com.oops;

public interface Animal {

	int x = 10;

	void method1();

	void eat();

	void walk();

	String sound();

	default void sleep() {
		System.out.println(" animal can sleep in at nigth");
	};

}
