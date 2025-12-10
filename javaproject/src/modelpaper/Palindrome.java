package modelpaper;

public class Palindrome {

	public static void main(String[] args) {
		String name="madam";
		boolean rev=true;
		for(int i=0,j=name.length()-1; i<j;i++,j--) {
			if(name.charAt(i)!=name.charAt(j)) {
				rev=false;
				break;
			}
			
		}
		System.out.println(rev);
		

	}

}
