package com.fileio;

import java.io.File;
import java.io.IOException;

//WAP to find the count of a file in a given folder in given folder and 
public class Testfiledemo3 {

	public static void main(String[] args) throws IOException {
		File f = new File("C:\\New folder\\kalpana html");
		String[] names=f.list();
		int count =0;
		for(String name:names) {
			System.out.println(name);
			count++;
		}
		System.out.println("Total space"+f.getTotalSpace());
		System.out.println("Free space"+f.getFreeSpace());
		System.out.println("path:"+f.getAbsolutePath());
		System.out.println("path1:"+f.getCanonicalPath());
		System.out.println("*********count of files:"+count);
	}

}
