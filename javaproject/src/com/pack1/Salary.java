package com.pack1;

public class Salary {
   
	 public static void main(String[] args) {
	    	
	        double grossSalary = 5000;
	        double pfPercentage = 5000 *7/100;
	        double daPercentage = 5000*3/100;

	        double pfDeduction = grossSalary * pfPercentage / 100;

	        double daAllowance = grossSalary * daPercentage / 100;

	        double netSalary = grossSalary + daAllowance - pfDeduction;
	        
	        System.out.println("Gross Salary: " + grossSalary);
	        System.out.println("PF Deduction: " + pfDeduction);
	        System.out.println("Dearness Allowance: " + daAllowance);
	        System.out.println("Net Salary: " + netSalary);
	 }
	
	
}