package com.constructor;

public class Accesscontrol {
	String Employeename;
	boolean hasAccessCard;
	boolean BiometricMatch;
	boolean isBlacklist;
	boolean doorHasPower;
	
	
	Accesscontrol(String Employeename,boolean hasAccessCard,boolean BiometricMatch,boolean isBlacklist,boolean doorHasPower){
		
	    this.Employeename=Employeename;
	    this.hasAccessCard=hasAccessCard;
	    this.BiometricMatch=BiometricMatch;
	    this.isBlacklist=isBlacklist;
	    this.doorHasPower=doorHasPower;
	}
	
	boolean canaccess() {
		return hasAccessCard && BiometricMatch && ! isBlacklist && doorHasPower ;
		
	}
	void displayResult() {
		System.out.println("enter a employeename:"+Employeename);
	
	System.out.println("access granted:"+canaccess());	
	}
	
	public static void main(String[] args) {
		System.out.println("main method started");
		Accesscontrol a= new Accesscontrol("kalpi",true,false,true,false);
		Accesscontrol a1= new Accesscontrol("kalpi",false,false,true,false);
		Accesscontrol a2= new Accesscontrol("kalpi",true,true,true,true);
		Accesscontrol a3= new Accesscontrol("kalpi",true,false,true,false);
		Accesscontrol a4= new Accesscontrol("kalpi",true,true,true,false);
		a.displayResult();
		a1.displayResult();
		a2.displayResult();
		a3.displayResult();
		a4.displayResult();
		
	}

}
