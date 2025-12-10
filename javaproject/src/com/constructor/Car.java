package com.constructor;

import java.util.Scanner;

public class Car {
	String brand;
	String model;
	int year;
	String colour;
	String engineCapacity;
	String Iselectric;
	
	Car(){	
	}
	Car(String brand,String model,int year,String colour,String engineCapacity,String Iselectric){

		this.brand=brand;
		this.model = model;
		this.year =year;
		this.colour = colour;
		this.engineCapacity =engineCapacity;
		this.Iselectric = Iselectric;	
	}
	void displaydetails(){
		System.out.println("name of the brand:"+this.brand);
		System.out.println("name of the model:"+this.model);
		System.out.println("year:"+this.year);
		System.out.println("colour of the car:"+this.colour);
		System.out.println("engineCapacity of the car:"+this.engineCapacity);
		System.out.println("Iselectric of the car:"+this.Iselectric);
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Car  C = new Car();
	    Scanner sc = new Scanner(System.in);
	    System.out.println("name of the car brand:");
		String brand =sc.nextLine();
		System.out.println("name of the model:");
		String model =sc.nextLine();
		System.out.println("year:");
		int year =sc.nextInt();
		System.out.println("colour of the car:");
		String colour =sc.nextLine();
		System.out.println("engineCapacity of the car:");
		String engineCapacity =sc.nextLine();
		System.out.println("Iselectric of the car:");
		String Iselectric =sc.nextLine();
	    Car c= new Car("bmw","abcd",2010,"black","100mi","yes");
	    C.displaydetails();
	    c.displaydetails();

	}

}
