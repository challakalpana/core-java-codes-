package com.collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class CollectionsTest1 {

	public static void main(String[] args) {
		Collection<Integer> con= new ArrayList<>(5);
		
		con.add(944174388);
		con.add(944174388);
		con.add(709342244);
		con.add(965243882);
		con.add(946743882);

       Collection<Integer> con1= new ArrayList<>(5);
		
		con1.add(944174388);
		con1.add(709816985);
		con1.add(630338459);
		con1.add(965234462);
		con1.add(123456798);
		System.out.println(con);
		System.out.println(con1);
		
		Collection<Integer> numbers= new ArrayList<>();
		numbers.addAll(con1);
		numbers.addAll(con);
	    System.out.println(numbers);
		
		List<Integer>common=new ArrayList<>(con);
		common.retainAll(con1);
		
		System.out.println(common);
		con.removeAll(common);
		con1.removeAll(common);
		
		System.out.println(con);
		System.out.println(con1);
	}

}
