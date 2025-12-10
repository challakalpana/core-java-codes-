package com.map;

import java.util.HashMap;
import java.util.Map;

public class Map3 {

	public static void main(String[] args) {
		Map<Integer,String>map= new HashMap<>(); 
		map.put(1,"kalpana");
		map.put(2,"kalpi");
		map.put(8,"sravs");
		map.put(4,"sandy");
		map.put(5,"keerthi");
		map.put(6,"abhi");
		map.put(7,"kammu");
		map.put(5, null);//5=null(5 value will be replace with keerthi to null.
      //this is a key value pairs.
		System.out.println(map);
		//String map=Map.get(2);
		//these is return the value
		System.out.println(map.get(1));//kalpana
		
		System.out.println(map.containsKey(1));//true because key will be in a list
		System.out.println(map.containsValue("abhi"));//true because value will be in a list
		//only vlaues can be printed.
		System.out.println(map.values());//kalpana, kalpi, sandy, null, abhi, kammu, sravs]
		
		System.out.println(map.entrySet());//[1=kalpana, 2=kalpi, 4=sandy, 5=null, 6=abhi, 7=kammu, 8=sravs]
		System.out.println(map.replace(4, "veera"));//sandy
		System.out.println();

	}

}
