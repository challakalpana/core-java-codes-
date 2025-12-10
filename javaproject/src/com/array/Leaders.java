package com.array;

public class Leaders {

	public static void main(String[] args) {
		int[] array = { 2, 3, 5, 2, 9, 8, 12, 20, 2 };
		int Rightvalue = Integer.MIN_VALUE;
		for (int i = array.length - 1; i >= 0; i--) {

			if (array[i]  > Rightvalue) {
				Rightvalue = array[i];
				System.out.println(Rightvalue + " ");
			}
		}

	}

}

/*
package ArraysPrograms;

public class LeadersInTheArray {
    public static void main(String[] args) {
        int[] array = {2, 3, 5, 2, 9, 8, 12, 20, 2};
        int maxFromRight = Integer.MIN_VALUE;

        for (int i = array.length - 1; i >= 0; i--) {
            if (array[i] > maxFromRight) {
                maxFromRight = array[i];
                System.out.print(maxFromRight + " ");
            }
        }
    }
}
*/