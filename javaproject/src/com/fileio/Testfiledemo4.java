package com.fileio;

import java.io.FileReader;
import java.io.IOException;

//WAP to read the content from a file to the console
public class Testfiledemo4 {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		FileReader fr = new FileReader("C:\\kalpanajava\\kalpi.txt");
        int i=fr.read();
        while(i!=-1) {
        	 System.out.print((char)i);
        	 Thread.sleep(1000);
        	 i=fr.read();
        }
        fr.close();
       
	}

}
