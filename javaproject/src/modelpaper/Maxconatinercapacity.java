package modelpaper;

import java.util.Arrays;

public class Maxconatinercapacity {
	    public static int minContainers(int[] packages, int capacity) {
	        Arrays.sort(packages);
	        int i = 0, j = packages.length - 1;
	        int containers = 0;

	        while (i <= j) {
	            if (packages[i] + packages[j] <= capacity) {
	                i++;
	                j--;
	            } else {
	                j--;
	            }
	            containers++;
	        }
	        return containers;
	    }

	    public static void main(String[] args) {
	        int[] p = {2,3,4,5,6};
	        System.out.println(minContainers(p, 10));
	    }
	}


