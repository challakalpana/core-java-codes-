package com.multithreading;

public class Multithreading1 extends Thread{

	public static void main(String[] args) {
		System.out.println("main method started");
		
		Multithreading1 t1=new Multithreading1();
				t1.start();
		for(int i=0;i<=10;i++) {
			System.out.println("main");
			 }
		System.out.println("current thread info:"+Thread.currentThread().getName());
		//hello();
	}
	
	@Override
  public void run() {
		 for(int i=0;i<=10;i++) {
		System.out.println("hello");
		 }
		System.out.println("current thread info:"+Thread.currentThread());
	}

}
  