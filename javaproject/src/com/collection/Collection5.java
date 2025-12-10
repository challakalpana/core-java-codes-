package com.collection;

import java.util.ArrayList;
import java.util.Collection;

public class Collection5 {

	public static void main(String[] args) {
		Collection<String> fruits=new ArrayList<>();
		fruits.add("banana");
		fruits.add("mango");
		fruits.add("apple");
		fruits.add("grapes");
		
		Object[] objs=fruits.toArray();
		for(Object obj:objs) {
			System.out.println(obj);
		}
		Collection<String> veggies=new ArrayList<>();
		veggies.add("banana");
		veggies.add("tamoto");
		veggies.add("bendies");
		veggies.add("potato");
	//retain all is used for common value will be return	
		fruits.retainAll(veggies);
		
		System.out.println(fruits);
		System.out.println(veggies);

	}

}
