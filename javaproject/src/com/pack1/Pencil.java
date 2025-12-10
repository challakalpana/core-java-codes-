package com.pack1;

public class Pencil {
	

	public static void main(String[] args) {
		int amount=50;
		int pens = 7;
		int buy = amount/pens;
		int remaining=amount%pens;
		System.out.println("total pens:"+ buy);
		System.out.println("remaining change"+remaining);

	}

}
