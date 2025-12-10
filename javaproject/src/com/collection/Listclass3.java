package com.collection;

import java.util.ArrayList;
import java.util.List;

public class Listclass3 {

	public static void main(String[] args) {
		ArrayList<Integer> l= new ArrayList<>();
		List<Integer> l1=l;
		l.add(10);
		l.add(6);
		l.add(5);
		l.add(11);
		l.remove(1);
		//l.set(67); //this error because [the method set(int, Integer) in the type List<Integer> is not applicable for the arguments (int)]
		//l.add(0,50);
		System.out.println(l);//[10, 5, 11]
		System.out.println(l.contains(l1));

	}

}
