package com.constructor;

public class Vechicles {
        int vechicleno;
        String brand;
        int baseprice;
  
          
        Vechicles(int vechicleno,String brand,int baseprice){
        	this.vechicleno = vechicleno;
        	this.brand = brand;
        	this.baseprice= baseprice;	
        }
         
       public void  dispaly(){
    	   System.out.println("Enter a vechicle number:"+vechicleno);
    	   System.out.println("Enter a vechicle brand:"+brand);
    	   System.out.println("Enter a vechicle baseprice:"+baseprice);
    	   
       }
       public static void main(String[] args) {
    	   Vechicles v = new Vechicles(56,"ertyui",678);
    		v.dispaly();
    	}
}

 class Bus extends Vechicles {
    int noofseats;
    
    Bus(int vechicleno,String brand,int baseprice,int noofsetas){
    	super(vechicleno,brand,baseprice);
    	this.noofseats= noofseats;		
    }
   void  displays(){
	   super.dispaly();
	 // this.noofseats = noofseats;
	   System.out.println("Enter a car number of seats:"+noofseats);
	   //this.noofseats = noofseats;
   }
    public static void main(String[] args) {
	Bus k = new Bus(56,"ertyui",544,98765);
	k.displays();
}

}

