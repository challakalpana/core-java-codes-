package com.map;

import java.util.HashMap;
import java.util.Map;

public class Map4 {

	public static void main(String[] args) {
		Map<Integer,String>map= new HashMap<>(); 
		map.put(null,"kalpana");
		map.put(2,null);
		map.put(null,"sravs");
		System.out.println(map);

}
}