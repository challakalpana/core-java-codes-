package com.testdatatype;
/*
public class Primematrix {
	int [][]arr= {{10,20,30},{40,50,60},{70,80,90}};


	public static void main(String[] args) {
		for(int i=0;i<3;i++) {
			for(int j=1;j<3;j++) {
				if(isprime(i+j)) {
					arr[i][j]=nextprime;
					nextprime=getNextPrime(nextprime);
				}
				
			}
		}

	static int getNextPrime(int nextprime2) {
		
		return 0;
	}

	private static boolean isprime(int n) {
		 if (n <= 1) 
        return false;
        for (int i = 2; i <= Math.sqrt(n); i++)
            if (n % i == 0) return false;
        return true;
    }

    static int nextPrime = 2;
	

} 
}
*/

public class Primematrix {
    static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++)
            if (n % i == 0) return false;
        return true;
    }

    static int nextPrime = 2;

    public static void main(String[] args) {
        int[][] arr = {
            {10,20,30},
            {40,50,60},
            {70,80,90}
        };

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (isPrime(i + j)) {
                    arr[i][j] = nextPrime;
                    nextPrime = getNextPrime(nextPrime);
                }
            }
        }

        for (int[] row : arr) {
            for (int x : row) System.out.print(x + " ");
            System.out.println();
        }
    }

    static int getNextPrime(int p) {
        p++;
        while (!isPrime(p)) p++;
        return p;
    }
}
