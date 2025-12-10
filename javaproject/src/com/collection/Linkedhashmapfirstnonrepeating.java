package com.collection;

import java.util.LinkedHashMap;
import java.util.Map;

public class Linkedhashmapfirstnonrepeating {

	public static void main(String[] args) {
		  String str = "sravs";
	        Character firstNonRepeating = findFirstNonRepeatingChar(str);
	        if (firstNonRepeating != null) {
	            System.out.println("First non-repeating character: " + firstNonRepeating);
	        } else {
	            System.out.println("No non-repeating character found.");
	        }
	    }

	    public static Character findFirstNonRepeatingChar(String str) {
	        Map<Character, Integer> charFrequency = new LinkedHashMap<>();
	        for (char c : str.toCharArray()) {
	            charFrequency.put(c, charFrequency.getOrDefault(c, 0) + 1);
	        }

	        for (Map.Entry<Character, Integer> entry : charFrequency.entrySet()) {
	            if (entry.getValue() == 1) {
	                return entry.getKey();
	            }
	        }

	        return null; 
	    }
	}
