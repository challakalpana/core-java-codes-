package com.pack1;

public class Studentmethod2 {
	public static int studentid=0;
	
	{
		studentid++;
	}
	//private int id;
	private String studentname;
	 private int studentage;
	 private int studentmarks; 
	 
	public Studentmethod2( String name,int age ,int marks) {
		//count studentid ++;
		// this.studentid = studentid++;
		 this.studentname = studentname;
		 this.studentage = studentage;
		 this.studentmarks = studentmarks;	
	}
	public void displayDetails() {
	System.out.println("Student id:"+ studentid);
	
	System.out.println("Student name:"+ studentname);

	System.out.println("Student age:"+studentage );
	System.out.println("Student marks:"+studentmarks );
	}
	public static void main(String[] args) {
		Studentmethod2 s = new Studentmethod2 ("kalpi", 22,97);
		Studentmethod2 s1 = new Studentmethod2("sravs", 23,97);
		Studentmethod2 s2 = new Studentmethod2("sandy", 24,97);
	System.out.println("student2 details");	
     s.displayDetails();
     s1.displayDetails();
     s2.displayDetails();
     
	}
}
