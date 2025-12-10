package com.InterviewProgramms;

//inheritence programm
	class Shape {
		  void draw1() { 
			  System.out.println("Drawing Shape");
			  }
		}
		public class Circle extends Shape {
		  void draw() { 
			  System.out.println("Drawing Circle"); 
			  }

       public static void main (String args[]){
    	   
    	   Circle c= new Circle();
    	   c.draw();
    	   c.draw1();
}
}


