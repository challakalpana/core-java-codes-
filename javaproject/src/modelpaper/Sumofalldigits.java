package modelpaper;

public class Sumofalldigits {

	public static void main(String[] args) {
		int num =123;
		int sum=0;
		for(int i=0;i<=num;i++) {
			while(num>0) {
				sum = sum+num%10;
				num=num/10;
				
			}
			System.out.println(sum);
		}

	}

}
