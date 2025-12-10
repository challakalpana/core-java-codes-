package com.collection;

import java.util.ArrayList;
import java.util.List;

public class Listclass2 {

	public static void main(String[] args) {
		List<Integer> numbers= new ArrayList<>();
		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		numbers.add(40);
		numbers.add(50);
	    System.out.println(numbers.remove(numbers.indexOf(10)));
		System.out.println(numbers);
		
		
		List<String> t20=new ArrayList<>();
		t20.add("Gill");
		t20.add("Abhishek");
		t20.add("Sanju");
		
		List<String> odi=new ArrayList<>();
		odi.add("Gill");
		odi.add("Virat");
		odi.add("Rohit");
		
		List<String> test=new ArrayList<>();
		test.add("Gill");
		test.add("siraj");
		test.add("jaddu");
		
		List<String> Crickteam=new ArrayList<>();
		System.out.println(Crickteam.size());
		Crickteam.addAll(t20);
		Crickteam.addAll(0,odi);
		Crickteam.addAll(1,test);
		
		System.out.println(Crickteam );
		System.out.println(Crickteam.remove("jaddu"));
		
		
	}

}
