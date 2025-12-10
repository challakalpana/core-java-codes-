package com.fileio; 
import java.io.File;
import java.io.IOException;
//Q)WAP to create a file in your system.
//Q)WAP to create a folder in your system.
public class Testfiledemo1 {
//throws is  a keyword to satifed the complier when you  have checked exception .
	public static void main(String[] args) throws IOException {
		  System.out.println("main method started");
        File f = new File("C:\\kalpanajava\\kalpi.pdf");
        if(!f.exists()) {
        	boolean iscreated =f.createNewFile();
        	if(iscreated) {
        		System.out.println("file has been created successfully");
        	}
        	else {
        		System.out.println("file has been created successfully");
        	}
        }
        	else {
        		System.out.println("the file is already exists with the given name!");
        	}
        	
        f.createNewFile();
        System.out.println("main method ended");
	}

}
