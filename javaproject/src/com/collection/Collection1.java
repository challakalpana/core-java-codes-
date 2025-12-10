package com.collection;

import java.util.ArrayList;
import java.util.Collection;

public class Collection1 {

	public static void main(String[] args) {
	
	//	object is a parent of all datatypes like int short string
		Collection <Object>c= new ArrayList<>(10);
		c.add(100);
		c.add(57);
		c.add("Kalpana");
		c.add(56.8);
		c.add(false);
		c.add(null);
		c.add('c');
		System.out.println(c);

	}

}
