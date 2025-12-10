package com.fileio;

import java.io.FileWriter;
import java.io.IOException;

public class Testfiledemo5 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started");
		//fw will create a file
		FileWriter fw= new FileWriter("C:\\kalpanajava\\kammu.txt");
		fw.write(65);
		fw.write('\n');
		fw.write('b');
		fw.write('\n');
		fw.write("hello");
		fw.write('\n');
		fw.write("good morning");
		//flush must use in some system because of print or 
		fw.flush();
		
		fw.close();
		
	}

}
