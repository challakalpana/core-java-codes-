package com.fileio;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class Testfiledemo8 {

	public static void main(String[] args) throws FileNotFoundException {
		System.out.println("main method started");
		PrintWriter pw= new PrintWriter("C:\\kalpanajava\\kalpi.txt");
		char[] ch = {'a','d','f'};
       pw.println();
       pw.println(true);
       pw.println('c');
       pw.println(100);
       pw.println(1234567890);
       pw.println("hello world");
       pw.println(234567890.000);
       pw.println(5.7f);
       pw.println(ch);
      // pw.println(t7);
       pw.flush();
	}

	
}
