package com.constructor;

public class Movie {
	String movie;
	String hero;
	String heroine;
	String director;
    double budget;
    Movie(){
    	
    }
    Movie(String director,double budget){
    	this.movie = movie;
    	this.hero=hero;
    	this.director=director;
     	this.budget=budget;
     	this.heroine = heroine;
 }
    Movie(Movie m2,String hero){
    	this.movie = movie;
    	this.hero=hero;
    	this.director=m2.director;
     	this.budget=budget;
     	this.heroine = m2.heroine;
    }
    
    Movie(Movie m3,String heroine,String name){
    	this.movie = movie;
		this.hero=hero;
    	this.director=m3.director;
     	this.budget=m3.budget;
     	this.heroine = heroine;
     }
    
	public static void main(String[] args) {
          System.out.println("main method started");
          
          System.out.println("discussion 3*************");
          Movie m1 = new Movie();
          m1.show();
          System.out.println("discussion 3*************");
          Movie m2 = new Movie("rajamouli",50000000000.00);
          m2.show();
          System.out.println("discussion 3*************");
          Movie m3 = new Movie(m2,"Maheshbabu","rashmika");
          m3.show();
          System.out.println("discussion 4*************");
          Movie m4 = new Movie(m3,"rashmika","james bond 007");
          m4.show();
          
	}
      void show() {
    	  System.out.println("Main method started");
    	  System.out.println("name of the movie:"+movie);

    	  System.out.println("hero name:"+hero);

    	  System.out.println("heroine name:"+heroine);

    	  System.out.println("director name:"+director);
    	  System.out.println("budget:"+budget);


      }
}
