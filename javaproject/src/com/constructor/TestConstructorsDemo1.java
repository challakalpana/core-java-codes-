package com.constructor;

public class TestConstructorsDemo1 {
       String model;
       String brand;
      //there is no defalut constructor show the error in  27 because they will be a default constuctor.
      TestConstructorsDemo1(){   
      }
       TestConstructorsDemo1(String model ,String brand){
    	   this.model=model;
    	   this.brand = brand;
       }
   // void dispaly(){
	//	System.out.println("Name of the brand:"+model);
		//System.out.println("Name of the brand:"+brand);
      //}
      
	public static void main(String[] args) {
		//TestConstructorsDemo1 t = new TestConstructorsDemo1();
		System.out.println("Main method started");
		TestConstructorsDemo1 t = new TestConstructorsDemo1("vivo","qwer");	
		System.out.println("Name of the brand:"+t.brand);
		System.out.println("Name of the MODEL:"+t.model);
		TestConstructorsDemo1 t1 = new TestConstructorsDemo1("vivo","hjhvb");	
		System.out.println("Name of the brand:"+t1.brand);
		System.out.println("Name of the brand:"+t1.model);
		TestConstructorsDemo1 t2 = new TestConstructorsDemo1();	
		System.out.println("Name of the brand:"+t2.model);
		System.out.println("Name of the brand:"+t2.brand);


		
	}

}
