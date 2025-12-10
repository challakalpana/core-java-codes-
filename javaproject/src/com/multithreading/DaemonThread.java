package com.multithreading;

public class DaemonThread extends Thread {

	public static void main(String[] args) {
		System.out.println("main method started");
		DaemonThread t= new DaemonThread();
		//Thread.currentThread().setDaemon(false);
		t.setDaemon(true);
		t.start();
		//t.setDaemon(true);
		for(int i=1;i<5;i++) {
			System.out.println("main");
			
		}
		//System.out.println(Thread.currentThread().isDaemon());
		System.out.println("main method started");

	}
	@Override
	public void run() {
		for(int i=1;i<=5;i++) {
			System.out.println("run");
		}
	}

}
