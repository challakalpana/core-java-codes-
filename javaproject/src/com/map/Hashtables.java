package com.map;

import java.util.Hashtable;
//import java.util.Map;

public class Hashtables {

	public static void main(String[] args) {
		Hashtable<Integer,String> hash= new Hashtable<>();
		//Exception in thread "main" java.lang.NullPointerException
		//because Hashtable doesnot allows null values.
		//hash.put(1,null); =====error===
		
		hash.put(1,"kammu");//{1=kammu}

		System.out.println(hash);

	}

}
