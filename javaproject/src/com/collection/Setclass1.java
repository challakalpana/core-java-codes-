package com.collection;

import java.util.SortedSet;
import java.util.TreeSet;

public class Setclass1 {

	public static void main(String[] args) {
		SortedSet<Integer> ss =new TreeSet<Integer>();
		ss.add(10);
		ss.add(20);
		ss.add(24);
		ss.add(33);
		ss.add(23);
		ss.add(100);
		ss.add(26);
		ss.add(46);
		ss.add(78);
		ss.add(89);
		
		System.out.println(ss);
		System.out.println(ss.reversed());
		
		System.out.println(ss.last());
		System.out.println(ss.first());
		
		System.out.println(ss.tailSet(33));
		System.out.println(ss.tailSet(56));
		
		System.out.println(ss.headSet(33));
		System.out.println(ss.headSet(56));
		
		System.out.println(ss.subSet(10,46));
		
				

	}

}
