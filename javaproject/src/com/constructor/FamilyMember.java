package com.constructor;
//import java.util.Scanner;

public class FamilyMember {
	String name;
	String relation;
	int age;
	
	FamilyMember(){
		this("abhi");
		System.out.println("no arg constructor");	
	}
	FamilyMember(String name){
		this(name,"sis");
		System.out.println("one arg constructor");	
		//this.name = name;
	}
	FamilyMember(String name, String relation){
		this("kalpi",relation,24);
		System.out.println("two arg constructor");
		//this.name = name;
		//this.relation = relation;
	}
	FamilyMember(String name,String relation,int age){
		System.out.println("three arg constructor");
		this.name = name;
		this.relation = relation;
		this.age = age;
	}
	
	void displayInfo(){
		System.out.println("enter a name:"+name);
		System.out.println("enter a relation:"+relation);
		System.out.println("entera a age:"+age);
        System.out.println("******************************");

	}
	
	public static void main(String[] args) {
              System.out.println("main method started");
             // Scanner sc = new Scanner (System.in);
              FamilyMember f = new FamilyMember();
             FamilyMember f1 = new FamilyMember("kammu","sister",28);
              f1.displayInfo();
              f.displayInfo();
              System.out.println("main method ended");
              
	}
	
}
