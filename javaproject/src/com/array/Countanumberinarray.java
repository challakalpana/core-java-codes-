/*
 * package com.array;

public class Countanumberinarray {

	public static void main(String[] args) {
		int repeatednumber=0;
		int count=1;
		int arr[]= {2,3,4,5,1,1,8,6,2};
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
				if(arr[i]==arr[j] && arr[i]!=arr[j]) {
					repeatednumber=arr[i];
					System.out.println(repeatednumber);
					count++;
				}
			}
			
		}
	}

}*/

package com.array;

public class Countanumberinarray {

	public static void main(String[] args) {
		//int repeatednumber = 0;

		int arr[] = { 2, 3, 4, 5, 1, 1, 8, 6, 2 };
		System.out.println("repeated numbers:");
		for (int i = 0; i < arr.length; i++) {
			int count = 1;
			if (arr[i] != 0) {
				for (int j = i+1; j < arr.length; j++) {
					if (arr[i] == arr[j]) {
						count++;
						arr[j] = 0;

					}
				}
				if (count > 1) {
					System.out.println(arr[i] + "-" + count);

				}
			}

		}
	}
}
