package com.stringhandling;

public class TestStrDemo8 {

	public static void main(String[] args) {
		String sb="hello";
	//	Dog d="puppy";
		StringBuffer db= new StringBuffer("java");
		System.out.println("java".contentEquals(sb));
		
		String [] arr= {"kalpi","abhi","kammu","veera","keerthi","sravs","sandy"};
	for (String a:arr) {
		if(a.toLowerCase().contains("ee") || a.toLowerCase().contains("s")){
			System.out.println(a);
		}
	}
	
	String s="java";
	String s1="java";
	System.out.println(s.contentEquals(s1));
	System.out.println("*******************************"); 
	     String str2="Srikanth";
		String str3="withSrikanth";
		System.out.println(str2.concat(str3));
		String str1="java";
		System.out.println(str1.codePointAt(3)); 
		System.out.println(str2.codePointBefore(3));
		System.out.println(str2.codePointCount(3,7));
		
	}

}
