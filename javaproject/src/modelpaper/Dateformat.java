package modelpaper;

import java.util.Scanner;

public class Dateformat {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter a date:");
		String date=sc.nextLine();
	
		boolean isdate=date.matches("\\d{2}-\\d{2}-\\d{4}");
		System.out.println(isdate);
		
	}

}
