package com.operator;

public class RightShifOperator {

	public static void main(String[] args) {
		int a= 60;
		int b = 3;
		System.out.println("left shif operator");
		System.out.println( a << b); //left shift operator
		//System.out.println( a +<< b); //left shift operator
		/*
		      256   128   64   32   16   8   4   2   1
		      
		       0     0    0    1    1    1   1   0    0
left shift           1    1    1    1      
               0     0    0    1    1    1   1   0    0
right shift                                  1   1    1 
		      
		 */
		System.out.println("right shif operator");
		System.out.println(a >>+ b);

	}

}