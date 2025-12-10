package modelpaper;

public class Poweroperator {

	public static void main(String[] args) {
		// one way*********
//		int a=2;
//		int b= 5;
//		int res=(int) Math.pow(a, b);
//		
//		System.out.println("result:"+res);
		// second way

		int a = 2;
		int b = 5;
		int res = 1;
		for (int i = 1; i <= b; i++) {
			res = res * a;
		}
		System.out.println(res);

		System.out.println("********************************");

		// power without Math.pow
//		    public static int power(int base, int exp) {
//	        int result = 1;
//		        for (int i = 0; i < exp; i++) {
//		            result = multiply(result, base);
//	        }
//        return result;
//		    }
//
//		    public static void main(String[] args) {
//	        System.out.println(power(2, 5)); // 32
//		    }
//		}

	}

}
