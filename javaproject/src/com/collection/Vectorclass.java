package com.collection;

import java.util.Vector;

public class Vectorclass {
	    public static void main(String[] args) {

	        Vector v = new Vector();

	        v.add("Kalpana");
	        v.add("Java");
	        v.add(100);

	        System.out.println("Vector: " + v);

	        v.remove(2);
	        System.out.println("After removal: " + v);

	        System.out.println("Capacity: " + v.capacity());
	        System.out.println("Size: " + v.size());
	    }
	}
