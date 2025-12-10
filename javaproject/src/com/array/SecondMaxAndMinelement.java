package com.array;

import java.util.Arrays;

public class SecondMaxAndMinelement {
    public static void main(String[] args) {
    	int []arr= {8,7,2,5,3,1}; 
    	int max = Integer.MIN_VALUE;
        int secondmax = Integer.MIN_VALUE;
        int min= Integer.MAX_VALUE;
        int secondmin = Integer.MAX_VALUE;
      
        for (int num : arr) {
            // For maximum
            if (num > max) {
                secondmax = max;
                max = num;
            } else if (num > secondmax && num < max) {
                secondmax = num;
            }
		   if (num > min) { 
			   secondmin = min;
			   min=num;
		   } else if (num < secondmin && num > min) { 
			   secondmin = num; 
		   } 
		  }
    	System.out.println("Second minimum element:"+secondmin);
    	System.out.println("Second maximum element:"+secondmax);
      
}
}
