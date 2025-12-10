package com.pack1;

public class Block {
	 static {
		System.out.println("hello static block 1");
	}
	static {
		System.out.println("hello static block 2");
		//to create any object for one
		//Block s= new Block();
	}
	{
		System.out.println("hello instance block");
	}

	public static void main(String[] args) {
		
		//Block k= new Block();
		System.out.println("helllo main method");
		Block k= new Block();
		

	}

}
