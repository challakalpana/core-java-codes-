package com.array;

public class Rotationarray {
	
	private static void reverse(int[][]arr,int start,int end) {
	//int temp=0;
	/*
	while(start<end) {
		temp=arr[start];
		arr[start]=arr[end];
		arr[end]=temp;
		start++;
		end--;
	}
	*/
	}

	public static void main(String[] args) {
		int[][] arr = { {1,2},{3,4}};
		
       reverse(arr,0,arr.length-1);
		System.out.println("main method strated");
		  for (int a[] : arr) {
			for (int[] arr1 :arr) {
				System.out.println(arr1+ " ");
			}
			System.out.println();
		}
	}
	}

	

	
/*

    public static void main(String[] args) {
        int[][] array = {
            {1, 2},
            {3, 4}
        };

        int[][] rotatedArray = rotate180(array);

        System.out.println("Original Array:");
        printArray(array);

        System.out.println("Rotated Array:");
        printArray(rotatedArray);
    }

    public static int[][] rotate180(int[][] array) {
        int rows = array.length;
        int cols = array[0].length;
        int[][] rotatedArray = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                rotatedArray[rows - 1 - i][cols - 1 - j] = array[i][j];
            }
        }

        return rotatedArray;
    }

    public static void printArray(int[][] array) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[0].length; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
    }
}

 */
 

