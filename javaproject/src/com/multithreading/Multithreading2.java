package com.multithreading;

public class Multithreading2 extends  Thread {
		
		void main() {
		System.out.println("main method started");
		long start = System.currentTimeMillis();
		
		Multithreading2 t= new Multithreading2();
		t.start();
		
		for (int i = 0; i <= 20; i++) {
			System.out.println("main: " + i);
		}
		
		//run();
		System.out.println("main method ended");
		long end = System.currentTimeMillis();
		System.out.println("total time taken:"+(end-start));
		
	}
		@Override
	
public void run() {
		System.out.println("welcome method strated");
		for (int i = 0; i <= 20; i++) {
			System.out.println("welcome: " + i);
		}

		System.out.println("welcome method end");

	}

}
