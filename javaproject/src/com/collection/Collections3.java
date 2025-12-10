package com.collection;

import java.util.ArrayList;
import java.util.Collection;

public class Collections3 {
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
			
			//boys.clear();
			//students.clear();
			
			System.out.println(students);
			System.out.println(boys);
		//	boys.add("Teja");
			System.out.println(boys.contains("Arun"));
		    System.out.println(students.containsAll(boys));	
		    
		//	for(String student:students) {
		//		System.out.println(student);
		//	}
			

		}

	}