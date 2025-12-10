package com.exceptionhandling;

public class Stringoutofboundexception {

	public static void main(String[] args) {
	
		System.out.println("Main method started");
		int arr []=new int [5];
		try {
			int a=100/2;
			
			System.out.println("in try block");
			arr[0]=2;
			arr[1]=3;
			arr[2]=5;
			arr[3]=6;
			arr[4]=7;
			//arr[5]=9;
			String k="kalpana";
			System.out.println(k.charAt(a));
		}
		catch(ArithmeticException e) {
			System.err.println("in catch block ae");
			System.out.println(e.getMessage());
			
		}
		catch(ArrayIndexOutOfBoundsException aob ){
			System.err.println("in catch block aobe");
		}
		catch(StringIndexOutOfBoundsException String ){
			System.err.println("in catch block String");
		}
		System.out.println("Main method ended");
	
	}

}
