package com.collection;

import java.util.NavigableSet;
import java.util.TreeSet;

public class Navagabileset {

	public static void main(String[] args) {
		NavigableSet<Integer> ss =new TreeSet<Integer>();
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
		System.out.println(ss.floor(100));
		System.out.println(ss.ceiling(400));
		
		System.out.println(ss);

	}

}
