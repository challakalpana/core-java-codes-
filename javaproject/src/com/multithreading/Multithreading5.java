package com.multithreading;

class Numbers extends Thread{
	@Override
	public void run() {
		System.out.println("Numbers info called & name: "+Thread.currentThread().getName());
	
           for(int i=0;i<=10;i++) {
		System.out.println("Numbers :"+i);	
		}
	}
	
}
class Letters extends Thread{
	@Override
	public void run() {
		char letter='a';
		System.out.println("Letters info called & name: "+Thread.currentThread().getName());
           for(int i=0;i<10;i++) {
		System.out.println("Letters :"+letter);	
		letter++;
		}
	}
	
}
public class Multithreading5 {

	public static void main(String[] args) {
		System.out.println("main method started");
		

		Numbers n= new Numbers();
		Letters l= new Letters();
		
		
		n.start();
		l.start();
		


	}

}
