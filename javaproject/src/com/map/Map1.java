package com.map;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Map1 {

	public static void main(String[] args) {
		Map<String,String> m1=new HashMap<>();
		m1.put("tg", "telengana");
		m1.put("ap", "Andhrapradesh");
		m1.put("tn", "tamilnadu");
		m1.put("ka", "karnataka");
		 
		System.out.println(m1.put("ar","arunalachalpradesh"));
		System.out.println(m1.put("br", "bihar"));
		System.out.println(m1.put("tg", "hyd"));
		System.out.println(m1);//{===================}
		System.out.println(m1.containsKey("telengana"));
		System.out.println(m1.containsValue("hyd"));
		System.out.println(m1.get("tn"));
		System.out.println(m1.get("th")); 
		
		System.out.println("Representing a map one after one");
		System.out.println("**************************");
		Set<Map.Entry<String,String>>entries=m1.entrySet();//[............]
		System.out.println(entries);
		
		for(Entry<String,String> entry:entries) {
			System.out.println(entry.getKey()+"->"+entry.getValue());
		}
	}

}
  