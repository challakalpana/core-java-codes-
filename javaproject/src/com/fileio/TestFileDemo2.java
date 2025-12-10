package com.fileio;

import java.io.File;
import java.io.IOException;

public class TestFileDemo2 {
	
		public static void main(String[] args) throws IOException {
			  System.out.println("main method started");
	        File f = new File("C:\\kalpanajava");
	        f.mkdir();
	        File f1=new File(f,"abhi.txt");
	        f1.createNewFile();
	        System.out.println("main method ended");
		}
}
