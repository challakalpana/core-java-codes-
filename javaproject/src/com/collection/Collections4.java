package com.collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class Collections4 {

	public static void main(String[] args) {
		Collection<String> names=new ArrayList<>();
		
		names.add("Kammu");
		names.add("kalpi");
		names.add("sravs");
		names.add("keerthi");
		names.add("ammu");
		names.add("namess");
		
Collection<String> names1=new ArrayList<>();
		
		names.add("abhi");
		names.add("mouli");
		names.add("sandy");
		Collection<String> family=new ArrayList<>();
		family.addAll(names);
		family.addAll(names1);
		
		family.removeAll(names1);
		System.out.println(family);
		
		
		System.out.println("**********************");
		
		names.remove("ammu");
		System.out.println(names);
		for(String name:names) {
			System.out.println(name);
		}
		System.out.println("**********ittarator********");
		
		Iterator <String> itr =names.iterator();
		while(itr.hasNext()) {
			if(itr.next().equals("kalpi")) {
				itr.remove();
			}
		//	System.out.println(itr.next());
		}
		System.out.println(names);
	}

}
