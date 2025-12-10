package com.pack1;

public class Java {
//instance variable
	int studentid;
     String studentname;
     int studentnumber;
     //static variable
     static String studentcollegename="nri junior college";
     static int studentcollegeid=1234;
  
	public static void main(String[] args) {
		System.out.println("==============student1========================");
		System.out.println("student college name:"+studentcollegename);
		System.out.println("student college id:"+studentcollegeid);
		
		Java k=new Java();
		k.studentid=2343;
		k.studentname="kalpi";
		k.studentnumber=1234567890;
		
		System.out.println("student name:"+k.studentname);
		System.out.println("student id:"+k.studentid);
		System.out.println("student number:"+k.studentnumber);

	System.out.println("==============student2========================");
	System.out.println("student college name:"+studentcollegename);
	System.out.println("student college id:"+studentcollegeid);
	
	Java s=new Java();
	s.studentid=1234;
	s.studentname="sravs";
	s.studentnumber=987665432;
	
	System.out.println("student name:"+s.studentname);
	System.out.println("student id:"+s.studentid);
	System.out.println("student number:"+s.studentnumber);
	
		System.out.println("==============student3========================");
		System.out.println("student college name:"+studentcollegename);
		System.out.println("student college id:"+studentcollegeid);
		
		Java sa=new Java();
		sa.studentid=2378;
		sa.studentname="sandy";
		sa.studentnumber=1234567355;
		
		System.out.println("student name:"+sa.studentname);
		System.out.println("student id:"+sa.studentid);
		System.out.println("student number:"+sa.studentnumber);
		
		
			System.out.println("==============student4========================");
			
			String studentcollegename="nri vidya junior college";
		    int studentcollegeid=12345;
		    
			System.out.println("student college name:"+studentcollegename);
			System.out.println("student college id:"+studentcollegeid);
			
			
			Java ke=new Java();
			ke.studentid=8765;
			ke.studentname="keerthi";
			ke.studentnumber=1987654323;
			
			System.out.println("student name:"+ke.studentname);
			System.out.println("student id:"+ke.studentid);
			System.out.println("student number:"+ke.studentnumber);
			
			
				System.out.println("==============student5========================");
				System.out.println("student college name:"+studentcollegename);
				System.out.println("student college id:"+studentcollegeid);
				
				Java y=new Java();
				y.studentid=2773;
				y.studentname="yamuna";
				y.studentnumber=1245678760;
				
				System.out.println("student name:"+y.studentname);
				System.out.println("student id:"+y.studentid);
				System.out.println("student number:"+y.studentnumber);
}
}




