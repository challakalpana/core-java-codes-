package com.pack1;

public class Datatype2 {
	
	int a =1845678999;
	byte b= (byte)a;
	float f = 1255555555555555566667.89f;
	byte k=(byte)f;
	long l=8345645789000989879l;
	int i=(int)l;
	
	public static void main(String[] args) {
		Datatype2 d = new Datatype2();
		System.out.println("a:"+ d.b);
		System.out.println("k:"+ d.k);
		System.out.println("a:"+ d.i);
		
	}

}
