package com.multithreading;

class AudioInfo extends Thread{
	@Override
	public void run() {
		System.out.println("audio info called & name: "+Thread.currentThread().getName());
           for(int i=0;i<=10;i++) {
		System.out.println("Audio :"+i);	
		}
	}
	
}
class VedioInfo extends Thread{
	@Override
	public void run() {
		System.out.println("vedio info called and name: "+Thread.currentThread().getName());
		for(int i=0;i<=10;i++) {
			System.out.println("Vedio :"+i);	
			}
	}
}
class TimerInfo extends Thread{
	@Override
	public void run() {
		System.out.println("timer info called & name: "+Thread.currentThread().getName());
		for(int i=0;i<=10;i++) {
			System.out.println("timer :"+i);	
			}
	}
}

public class Multithreading4 {

	public static void main(String[] args) {
		
		System.out.println("main method started");
		AudioInfo a= new AudioInfo();
		VedioInfo v= new VedioInfo();
		TimerInfo t= new TimerInfo();
		
		a.start();
		v.start();
		t.start();
		
	}

}
