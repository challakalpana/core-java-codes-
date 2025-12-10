package com.collection;

import java.util.HashSet;

public class Set {

	public static void main(String[] args) {
		String a = "kalpi";
		String b = "abhi";
		String c = "mohan";
		String d = "sohan";
		String e = "mohan";

		System.out.println("hashcode of a:" + a.hashCode());
		System.out.println("hasdhcode of b:" + b.hashCode());
		System.out.println(c.hashCode());

		HashSet<String> set = new HashSet<>();

		set.add(e);
		set.add(a);
		set.add("mannu");
		System.out.println(set);
	}

}
