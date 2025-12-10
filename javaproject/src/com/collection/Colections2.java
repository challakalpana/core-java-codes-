package com.collection;

import java.util.ArrayList;
import java.util.Collection;

public class Colections2 {

	public static void main(String[] args) {
		Collection<String> girls= new ArrayList<>();
		girls.add("Kalpana");
		girls.add("keerthi");
		girls.add("sravani");
		girls.add("divya");
		System.out.println(girls);
		Collection<String> boys= new ArrayList<>();
		boys.add("mouli");
		boys.add("sandeep");
		boys.add("srinu");
		boys.add("mahesh");
		System.out.println(boys);
		
		Collection<String> students=new ArrayList<>();
		students.addAll(boys);
		students.addAll(girls);
		for(String student:students) {
			System.out.println(student);
		}
		

	}

}
