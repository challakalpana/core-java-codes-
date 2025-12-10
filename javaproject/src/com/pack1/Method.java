package com.pack1;

public class Method {
	static int a;
	int b=10;
	static {
		 Method k =new Method();
		 k.name();
         k.college();

	}
	
	public static void name() {
		System.out.println("hello good morning");
			}
	public  void college() {
		System.out.println("nri junior college");
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
          System.out.println("hello main method");
          Method k =new Method();
          k.name();
          k.college();
          
	}

}
