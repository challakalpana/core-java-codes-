package com.accessmodifiers;

public class TestStudent {

		public static void main(String[] args) {
			
	       TestAccess1 t = new TestAccess1();
			t.setname("bhuvana");
			t.setage(21);
			t.setid(2106);
			t.setCollege_Name("ST'ANNS");
			
			System.out.println(t.getname());
			System.out.println(t.getage());
			System.out.println(t.getid());
			System.out.println(t.getCollege_Name());
			
		}

	}