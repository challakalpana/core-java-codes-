package com.constructor;

public class TestConstructorDemo2 {
      static String model="apache";
      static String brand="branded";
      
      //there is no defalut constructor show the error in  27 because they will be a default constuctor.
      
     TestConstructorDemo2(){ 
    	 model ="abcd";
    	 brand="kalpi";
      }
      
      //parameterized
       TestConstructorDemo2(String model ,String brand){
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
		//TestConstructorDemo2 t = new TestConstructorDemo2("vivo","qwer");	
		System.out.println("Name of the brand:"+brand);
		System.out.println("Name of the MODEL:"+model);
		TestConstructorDemo2 t2 = new TestConstructorDemo2();	
		System.out.println("Name of the brand:"+t2.brand);
		System.out.println("Name of the model:"+t2.model);
	}

}
