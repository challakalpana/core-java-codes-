package com.collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

 public class Listclass1 {

		// constructiom an empty list with an intial capacity of ten
		// if you are adding a 11th element then what is the capacity of array list...?
		// ans:15
		// if you are adding a 16th element then what is the capacity of array list...?
		// ans:22
		// if you are adding a 23th element then what is the capacity of array list...?
		// ans:33
	 
	 //CUrrent Capacity *3/2 = 10*3/2 = 15
	public static void main(String[] args) {
		List<Integer> l= new ArrayList<>();
		l.add(10);
		l.add(6);
		l.add(5);
		l.add(11);
		l.add(0,50);
	//	l.add(7,67);
		
		System.out.println(Integer.MAX_VALUE);
		System.out.println(l.size()); //13
		System.out.print(l);
		System.out.println();
		for(int i=0;i<l.size();i++) {
			System.out.print(l.get(i)+" ");
		}
		System.out.println();
		System.out.println("using foreach loop *************");
		for(Integer i:l) {
			System.out.print(i+" ");
		}
		System.out.println();
		System.out.println("using iterator");
		Iterator<Integer> itr=l.iterator();
		while(itr.hasNext()) {
			System.out.print(itr.next()+" ");
		}

	}

}
