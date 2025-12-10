package com.map;

import java.util.Map.Entry; 
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class Mapstringcharcounting{

	public static void main(String[] args) {
		System.out.println("main method strated");
		Map<Character,Integer>map= new HashMap<>();  
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a string");
		String str= sc.nextLine();
		
		//str to array of char
		char [] ch =str.toCharArray();
		
		for(char c:ch) {
			if(map.containsKey(c)) {
				map.put(c, map.get(c)+1);
			}
			else {
				map.put(c,1);
			}
			
		}  
		System.out.println(map);
		//****************second method***************
		Set<Entry<Character,Integer>> entries = map.entrySet();
		for(Entry<Character,Integer>e:entries)
			 System.out.println(e.getKey()+"->"+e.getValue());
		//System.out.println(map);

		}
	

	}


