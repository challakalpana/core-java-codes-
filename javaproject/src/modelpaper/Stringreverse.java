package modelpaper;

public class Stringreverse {

	public static void main(String[] args) {
		String input="hello";
		String rev=" ";
		for(int i=input.length()-1;i>=0;i--) {
			rev+=input.charAt(i);
		}
		System.out.println(rev);
			
		}

	}

