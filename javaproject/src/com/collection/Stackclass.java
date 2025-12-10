package com.collection;
import java.util.*;

public class Stackclass {

	public static void main(String[] args) {
		Stack<String> s1= new Stack<>();
		s1.push("kalpi");
		s1.push("abhi");
		s1.push("kammu");
		s1.push("sandy");
		s1.push("sravs");
		s1.push("veera");
		
		System.out.println(s1);
		System.out.println(s1.peek());//veera
		System.out.println(s1.pop());//veera
		System.out.println(s1.peek());//sravs
		
	}

}
