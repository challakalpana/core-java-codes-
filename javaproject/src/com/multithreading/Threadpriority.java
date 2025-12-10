package com.multithreading;

public class Threadpriority extends Thread {

	public static void main(String[] args) {
		System.out.println(Thread.currentThread());
		
		Threadpriority t= new Threadpriority();
		t.start();
		Thread.currentThread().setPriority(MAX_PRIORITY);
	// (Or)	Thread.currentThread().setPriority(10);
		System.out.println(Thread.currentThread());
		Thread.currentThread().getPriority();
		for(int i=1;i<20;i++) {
			System.out.println("main "+i);
		}

	}
	@Override
	public void run() {
		System.out.println("run method");
		System.out.println(Thread.currentThread());
		for(int i=1;i<20;i++) {
			System.out.println("run"+i);
		}
	}

}
